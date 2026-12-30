package gg.lode.lecternapi.api.manager;

import net.kyori.adventure.text.Component;
import gg.lode.lecternapi.api.hud.HudEasing;
import gg.lode.lecternapi.api.hud.HudElement;
import gg.lode.lecternapi.api.ui.AnnouncementBadge;
import gg.lode.lecternapi.api.ui.HudAnimation;
import gg.lode.lecternapi.api.ui.HudLayout;
import gg.lode.lecternapi.api.ui.HudShape;
import gg.lode.lecternapi.api.ui.WorldAnchor;
import org.bukkit.entity.Player;

import java.util.Set;

/**
 * Manages HUD rendering effects for players running the Lectern client mod.
 * Controls textures, text, player heads, buttons, letterboxing, and GUI scale.
 */
public interface IHUDManager {

    enum HorizontalAlignment {
        LEFT("left"),
        CENTER("center"),
        RIGHT("right");

        private final String value;

        HorizontalAlignment(String value) { this.value = value; }

        public String value() { return value; }
    }

    enum VerticalAlignment {
        TOP("top"),
        CENTER("center"),
        BOTTOM("bottom");

        private final String value;

        VerticalAlignment(String value) { this.value = value; }

        public String value() { return value; }
    }

    enum TextAlignment {
        AUTO("auto"),
        LEFT("left"),
        CENTER("center"),
        RIGHT("right");

        private final String value;

        TextAlignment(String value) { this.value = value; }

        public String value() { return value; }
    }

    /**
     * Renders a texture on the player's HUD.
     *
     * @param player the target player
     * @param reference a unique identifier for this texture element
     * @param textureId the texture identifier (e.g. "namespace:path")
     * @param x horizontal position
     * @param y vertical position
     * @param layer the render layer (z-index)
     * @param width the texture width
     * @param height the texture height
     * @param alpha the opacity (0.0 to 1.0)
     * @param horizontalAlignment horizontal alignment
     * @param verticalAlignment vertical alignment
     */
    void renderTexture(Player player, String reference, String textureId, float x, float y, int layer, float width, float height, float alpha, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment);

    /**
     * Removes a rendered texture from the player's HUD.
     *
     * @param player the target player
     * @param reference the unique identifier of the texture to remove
     */
    void removeTexture(Player player, String reference);

    /**
     * Renders a player head on the HUD.
     *
     * @param player the target player
     * @param reference a unique identifier for this head element
     * @param headUuid the UUID of the player whose head to render
     * @param x horizontal position
     * @param y vertical position
     * @param layer the render layer
     * @param width the head width
     * @param height the head height
     * @param horizontalAlignment horizontal alignment
     * @param verticalAlignment vertical alignment
     */
    void renderHead(Player player, String reference, String headUuid, float x, float y, int layer, float width, float height, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment);

    /**
     * Removes a rendered head from the player's HUD.
     */
    void removeHead(Player player, String reference);

    /**
     * Renders a player bust on the HUD.
     *
     * @param player the target player
     * @param reference a unique identifier for this player element
     * @param identifier the username or UUID of the player to render
     * @param x horizontal position
     * @param y vertical position
     * @param layer the render layer (z-index)
     * @param width the render width
     * @param height the render height
     * @param alpha the opacity (0.0 to 1.0)
     * @param horizontalAlignment horizontal alignment
     * @param verticalAlignment vertical alignment
     * @deprecated Player busts are no longer drawn. The bust was rendered by a third-party
     *             service from the player's name; the layout editor replaces it. This does
     *             nothing.
     */
    @Deprecated
    void renderPlayer(Player player, String reference, String identifier, float x, float y, int layer, float width, float height, float alpha, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment);

    /**
     * Removes a rendered player bust from the player's HUD.
     *
     * @deprecated Player busts are no longer drawn. The bust was rendered by a third-party
     *             service from the player's name; the layout editor replaces it. This does
     *             nothing.
     */
    @Deprecated
    void removePlayer(Player player, String reference);

    /**
     * Starts the button overlay layer with an optional blur amount.
     */
    void startButtonOverlay(Player player, float blur);

    /**
     * Stops the button overlay layer.
     */
    void stopButtonOverlay(Player player);

    /**
     * Adds a button to the button overlay.
     *
     * @param player the target player
     * @param reference a unique identifier for this button
     * @param textureId the button texture identifier
     * @param x horizontal position
     * @param y vertical position
     * @param width the button width
     * @param height the button height
     * @param alpha the opacity
     * @param horizontalAlignment horizontal alignment
     * @param verticalAlignment vertical alignment
     */
    void addButton(Player player, String reference, String textureId, int x, int y, int width, int height, float alpha, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment);

    /**
     * Removes a button from the button overlay.
     */
    void removeButton(Player player, String reference);

    /**
     * Clears all buttons from the button overlay.
     */
    void clearButtons(Player player);

    /**
     * Enables or disables the letterbox (black bars) effect on the player's screen.
     */
    void setLetterbox(Player player, boolean enabled);

    /**
     * Hides or shows the vanilla HUD on the player's screen.
     */
    void setHudHidden(Player player, boolean hidden);

    /**
     * Hides or shows the vanilla "New Recipes Unlocked!" toast. Recipes still reach the recipe book.
     * Sent again if the player reconnects.
     */
    default void setRecipeToastsHidden(Player player, boolean hidden) {
        // Backward-compatible no-op fallback; the real implementation overrides this.
    }

    /**
     * Overrides the GUI scale on the player's client.
     *
     * @param player the target player
     * @param scale the GUI scale value
     */
    void setGuiScale(Player player, int scale);

    /**
     * Resets the GUI scale to the player's default.
     */
    void resetGuiScale(Player player);

    /**
     * Displays a secondary progress bar on the player's HUD.
     *
     * @param player the target player
     * @param progress the bar progress (0.0 to 100.0)
     * @param red red color component (0-255)
     * @param green green color component (0-255)
     * @param blue blue color component (0-255)
     * @param alpha the opacity (0.0 to 1.0)
     */
    void showSecondBar(Player player, float progress, int red, int green, int blue, float alpha);

    /**
     * Hides the secondary progress bar.
     */
    void hideSecondBar(Player player);

    /**
     * Renders text on the player's HUD.
     * Plain strings are converted to JSON text components. MiniMessage and JSON strings are sent as-is.
     *
     * @param player the target player
     * @param reference a unique identifier for this text element
     * @param text the text content (plain string, MiniMessage format, or JSON text component)
     * @param x horizontal position
     * @param y vertical position
     * @param layer the render layer (z-index)
     * @param scale the text scale
     * @param horizontalAlignment horizontal alignment
     * @param verticalAlignment vertical alignment
     * @param textAlignment text alignment within the element
     */
    void renderText(Player player, String reference, String text, float x, float y, int layer, float scale, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, TextAlignment textAlignment);

    /**
     * Renders text on the player's HUD with a uniform opacity applied to the whole element.
     *
     * @param alpha element opacity, {@code 0.0} (transparent) to {@code 1.0} (opaque)
     * @see #renderText(Player, String, String, float, float, int, float, HorizontalAlignment, VerticalAlignment, TextAlignment)
     */
    default void renderText(Player player, String reference, String text, float x, float y, int layer, float scale, float alpha, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, TextAlignment textAlignment) {
        // Backwards-compatible fallback: older implementations render fully opaque.
        renderText(player, reference, text, x, y, layer, scale, horizontalAlignment, verticalAlignment, textAlignment);
    }

    /**
     * Renders a Kyori Adventure Component on the player's HUD.
     * The component is serialized to JSON for the client to parse.
     *
     * @param player the target player
     * @param reference a unique identifier for this text element
     * @param component the Adventure component to render
     * @param x horizontal position
     * @param y vertical position
     * @param layer the render layer (z-index)
     * @param scale the text scale
     * @param horizontalAlignment horizontal alignment
     * @param verticalAlignment vertical alignment
     * @param textAlignment text alignment within the element
     */
    void renderText(Player player, String reference, Component component, float x, float y, int layer, float scale, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, TextAlignment textAlignment);

    /**
     * Renders a Component on the player's HUD with a uniform opacity applied to the whole element.
     *
     * @param alpha element opacity, {@code 0.0} (transparent) to {@code 1.0} (opaque)
     * @see #renderText(Player, String, Component, float, float, int, float, HorizontalAlignment, VerticalAlignment, TextAlignment)
     */
    default void renderText(Player player, String reference, Component component, float x, float y, int layer, float scale, float alpha, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, TextAlignment textAlignment) {
        // Backwards-compatible fallback: older implementations render fully opaque.
        renderText(player, reference, component, x, y, layer, scale, horizontalAlignment, verticalAlignment, textAlignment);
    }

    /**
     * Removes rendered text from the player's HUD.
     *
     * @param player the target player
     * @param reference the unique identifier of the text to remove
     */
    void removeText(Player player, String reference);

    /**
     * Adds an item cooldown indicator on the player's HUD.
     *
     * @param player the target player
     * @param id the cooldown identifier
     * @param ticks the duration in ticks
     */
    void addItemCooldown(Player player, String id, int ticks);

    /**
     * Removes an item cooldown indicator from the player's HUD.
     *
     * @param player the target player
     * @param id the cooldown identifier to remove
     */
    void removeItemCooldown(Player player, String id);

    /**
     * Clears all item cooldown indicators from the player's HUD.
     *
     * @param player the target player
     */
    void clearItemCooldowns(Player player);

    // --- Individual HUD elements ---

    /**
     * Hides the given HUD elements on the player's client and shows every other one.
     * <p>
     * Full state, not a delta — pass the complete set each time and the client matches it, so
     * there's nothing to track server-side. An empty set shows everything.
     * <p>
     * Each element is suppressed at its own draw call, so the rest of the HUD keeps drawing
     * and nothing reflows. Note that vanilla positions the status bars relative to one
     * another: hiding hunger won't move hearts, and hiding hearts leaves the gap where they
     * were rather than sliding the rest down.
     *
     * @param player the target player
     * @param elements the elements to hide
     */
    default void setHiddenHudElements(Player player, Set<HudElement> elements) {
        // Backward-compatible no-op fallback; the real implementation overrides this.
    }

    /**
     * Hides or shows a single HUD element, leaving the others as they are.
     *
     * @param player the target player
     * @param element the element to change
     * @param hidden true to hide it, false to show it
     */
    default void setHudElementHidden(Player player, HudElement element, boolean hidden) {
        // Backward-compatible no-op fallback; the real implementation overrides this.
    }

    /**
     * Shows every HUD element again.
     *
     * @param player the target player
     */
    default void clearHiddenHudElements(Player player) {
        // Backward-compatible no-op fallback; the real implementation overrides this.
    }

    // --- Fades ---
    // All fade times are milliseconds. Zeros behave exactly like the fade-less overloads:
    // instant show, instant removal, unlimited lifetime.

    /**
     * Renders a texture with a fade envelope: fade-in on show, optional auto-expiring
     * lifetime with fade-out before expiry, and a graceful fade-out on removal.
     *
     * @param fadeInMillis fade-in length, 0 for instant
     * @param fadeOutMillis fade-out length (used both before expiry and on removal), 0 for instant
     * @param durationMillis lifetime before the element removes itself, 0 to keep until removed
     */
    default void renderTexture(Player player, String reference, String textureId, float x, float y, int layer, float width, float height, float alpha, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, long fadeInMillis, long fadeOutMillis, long durationMillis) {
        renderTexture(player, reference, textureId, x, y, layer, width, height, alpha, horizontalAlignment, verticalAlignment);
    }

    /**
     * Renders a player head with opacity and a fade envelope.
     *
     * @see #renderTexture(Player, String, String, float, float, int, float, float, float, HorizontalAlignment, VerticalAlignment, long, long, long)
     */
    default void renderHead(Player player, String reference, String headUuid, float x, float y, int layer, float width, float height, float alpha, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, long fadeInMillis, long fadeOutMillis, long durationMillis) {
        renderHead(player, reference, headUuid, x, y, layer, width, height, horizontalAlignment, verticalAlignment);
    }

    /**
     * Renders text with a fade envelope.
     *
     * @see #renderTexture(Player, String, String, float, float, int, float, float, float, HorizontalAlignment, VerticalAlignment, long, long, long)
     */
    default void renderText(Player player, String reference, String text, float x, float y, int layer, float scale, float alpha, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, TextAlignment textAlignment, long fadeInMillis, long fadeOutMillis, long durationMillis) {
        renderText(player, reference, text, x, y, layer, scale, alpha, horizontalAlignment, verticalAlignment, textAlignment);
    }

    /**
     * Renders a Component with a fade envelope.
     *
     * @see #renderTexture(Player, String, String, float, float, int, float, float, float, HorizontalAlignment, VerticalAlignment, long, long, long)
     */
    default void renderText(Player player, String reference, Component component, float x, float y, int layer, float scale, float alpha, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, TextAlignment textAlignment, long fadeInMillis, long fadeOutMillis, long durationMillis) {
        renderText(player, reference, component, x, y, layer, scale, alpha, horizontalAlignment, verticalAlignment, textAlignment);
    }

    /**
     * Renders a player bust with a fade envelope.
     *
     * @see #renderTexture(Player, String, String, float, float, int, float, float, float, HorizontalAlignment, VerticalAlignment, long, long, long)
     *
     * @deprecated Player busts are no longer drawn. The bust was rendered by a third-party
     *             service from the player's name; the layout editor replaces it. This does
     *             nothing.
     */
    @Deprecated
    default void renderPlayer(Player player, String reference, String identifier, float x, float y, int layer, float width, float height, float alpha, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, long fadeInMillis, long fadeOutMillis, long durationMillis) {
        renderPlayer(player, reference, identifier, x, y, layer, width, height, alpha, horizontalAlignment, verticalAlignment);
    }

    // --- Move animations ---
    // Glide an already-rendered element to a new position (same coordinate space and
    // alignment as it was rendered with). Zero duration snaps instantly. Retargeting
    // mid-move starts from the currently rendered position. No-ops on old clients.

    /** Glides a texture element to a new position. */
    default void moveTexture(Player player, String reference, float toX, float toY, long durationMillis, HudEasing easing) {
        // Backward-compatible no-op fallback; the real implementation overrides this.
    }

    /** Glides a head element to a new position. */
    default void moveHead(Player player, String reference, float toX, float toY, long durationMillis, HudEasing easing) {
        // Backward-compatible no-op fallback; the real implementation overrides this.
    }

    /** Glides a text element to a new position. */
    default void moveText(Player player, String reference, float toX, float toY, long durationMillis, HudEasing easing) {
        // Backward-compatible no-op fallback; the real implementation overrides this.
    }

    /**
     * Glides a player bust element to a new position.
     *
     * @deprecated Player busts are no longer drawn. The bust was rendered by a third-party
     *             service from the player's name; the layout editor replaces it. This does
     *             nothing.
     */
    @Deprecated
    default void movePlayer(Player player, String reference, float toX, float toY, long durationMillis, HudEasing easing) {
        // Backward-compatible no-op fallback; the real implementation overrides this.
    }

    /**
     * Shows an announcement badge — the centre-screen trapezoid banner.
     *
     * @deprecated The client no longer draws badges, so this does nothing. It stays callable while
     *     the plugins that use it are moved onto layouts, which can express the same banner and a
     *     good deal more. Expect it to go once they have.
     */
    @Deprecated(since = "1.1.40", forRemoval = true)
    default void showBadge(Player player, AnnouncementBadge badge) {
    }

    /**
     * Plays the badge's closing sweep.
     *
     * @deprecated Badges are retired; this does nothing. See {@link #showBadge}.
     */
    @Deprecated(since = "1.1.40", forRemoval = true)
    default void hideBadge(Player player) {
    }

    /**
     * Applies a group animation to every HUD element whose reference starts with
     * {@code refPrefix} — current and future, so ordering against ADDs doesn't matter.
     * Component elements are prefixed {@code "<componentId>:"}; prefer the
     * {@code IPacketComponentManager} overloads for those.
     */
    default void animateHudGroup(Player player, String refPrefix, HudAnimation animation) {
    }

    /** Fades every element with the prefix out over {@code fadeOutMs} and removes them. */
    default void fadeOutHudGroup(Player player, String refPrefix, int fadeOutMs) {
    }

    /**
     * Pins a marker to a point in the world for this player, replacing any anchor with the same
     * id — which is how a marker on something that moves is kept current.
     */
    void setAnchor(Player player, WorldAnchor anchor);

    /**
     * Unpins a marker. Any groups the anchor was positioning are left on screen: an anchor and
     * the elements it positions have separate lifetimes, so one can be removed without tearing
     * down the other.
     */
    void removeAnchor(Player player, String id);

    /** Removes every anchor for this player. */
    void clearAnchors(Player player);

    /**
     * Draws a solid — rectangle, circle, triangle and the rest. Re-sending the same reference
     * replaces it, and it groups, fades and moves like any other HUD element.
     */
    void renderShape(Player player, HudShape shape);

    /** Removes a shape by reference. */
    void removeShape(Player player, String reference);

    /**
     * Glides a shape to a new position over {@code durationMs}, easing as named. Zero snaps.
     */
    void moveShape(Player player, String reference, float x, float y, int durationMs, HudEasing easing);

    /**
     * Plays an editor-authored layout, and pushes any variables it carries.
     * <p>
     * A layout with no JSON replays one the client already holds under that id, so a screen
     * shown repeatedly is sent in full once.
     */
    void playLayout(Player player, HudLayout layout);

    /** Takes a layout off screen. */
    void stopLayout(Player player, String id);

    /** Takes every layout off screen. */
    void stopLayouts(Player player);

    /**
     * Sets a single {@code %token%} value without replaying a layout — the update path for a
     * value that changes while a screen is up.
     */
    void setLayoutVariable(Player player, String name, String value);

    /** Sets several at once, which is one packet rather than one per value. */
    void setLayoutVariables(Player player, java.util.Map<String, String> variables);

    /** Clears every layout variable. */
    void clearLayoutVariables(Player player);

    /**
     * Draws this player's GUI layouts the vanilla way (display entities) even though they have the
     * mod, or goes back to the mod. For checking how a page looks to a client without it.
     *
     * <p>Switching on takes every layout off the mod; switching off takes the vanilla screen down.
     * Neither replays anything, so whoever opened the pages opens them again after switching.
     *
     * @return whether it took: false when the server cannot draw vanilla screens
     */
    default boolean setVanillaRendering(Player player, boolean vanilla) {
        return false;
    }

    /** Whether {@link #setVanillaRendering} has this player on the vanilla screen. */
    default boolean isVanillaRendering(Player player) {
        return false;
    }

    /**
     * Takes down one badge slot by id, leaving the rest of the stack up.
     *
     * @deprecated Badges are retired; this does nothing. See {@link #showBadge}.
     */
    @Deprecated(since = "1.1.40", forRemoval = true)
    void hideBadge(Player player, String id);
}
