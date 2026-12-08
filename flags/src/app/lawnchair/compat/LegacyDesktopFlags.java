/*
 * Copyright (C) 2026 The Lawnchair Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package app.lawnchair.compat;

import android.os.Build;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;

import java.util.function.BooleanSupplier;

/** Reads desktop flags used by Launcher3 that are absent from Android 17 QPR2. */
public enum LegacyDesktopFlags {
    ENABLE_DESKTOP_APP_LAUNCH_ALTTAB_TRANSITIONS_BUGFIX(
            () -> DesktopModeFlags.ENABLE_DESKTOP_APP_LAUNCH_ALTTAB_TRANSITIONS_BUGFIX.isTrue()),
    ENABLE_DESKTOP_APP_LAUNCH_BUGFIX(
            () -> DesktopExperienceFlags.ENABLE_DESKTOP_APP_LAUNCH_BUGFIX.isTrue()),
    ENABLE_DESKTOP_APP_LAUNCH_TRANSITIONS_BUGFIX(
            () -> DesktopModeFlags.ENABLE_DESKTOP_APP_LAUNCH_TRANSITIONS_BUGFIX.isTrue()),
    ENABLE_DESKTOP_FIRST_FULLSCREEN_REFOCUS_BUGFIX(
            () -> DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_FULLSCREEN_REFOCUS_BUGFIX.isTrue()),
    ENABLE_DESKTOP_TRAMPOLINE_CLOSE_ANIMATION_BUGFIX(
            () -> DesktopModeFlags.ENABLE_DESKTOP_TRAMPOLINE_CLOSE_ANIMATION_BUGFIX.isTrue()),
    ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION(
            () -> DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION.isTrue()),
    ENABLE_DESKTOP_WINDOWING_EXIT_BY_MINIMIZE_TRANSITION_BUGFIX(
            () -> DesktopModeFlags
                    .ENABLE_DESKTOP_WINDOWING_EXIT_BY_MINIMIZE_TRANSITION_BUGFIX.isTrue()),
    ENABLE_DESKTOP_WINDOWING_EXIT_TRANSITIONS_BUGFIX(
            () -> DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_EXIT_TRANSITIONS_BUGFIX.isTrue()),
    ENABLE_DESKTOP_WINDOWING_MODALS_POLICY(
            () -> DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_MODALS_POLICY.isTrue()),
    ENABLE_DESKTOP_WINDOWING_PIP(
            () -> DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_PIP.isTrue()),
    ENABLE_DESKTOP_WINDOWING_QUICK_SWITCH(
            () -> DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_QUICK_SWITCH.isTrue()),
    ENABLE_DESKTOP_WINDOWING_SCVH_CACHE(
            () -> DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_SCVH_CACHE.isTrue()),
    ENABLE_DESKTOP_WINDOWING_TASKBAR_RUNNING_APPS(
            () -> DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_TASKBAR_RUNNING_APPS.isTrue()),
    ENABLE_DESKTOP_WINDOWING_WALLPAPER_ACTIVITY(
            () -> DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_WALLPAPER_ACTIVITY.isTrue()),
    ENABLE_DRAG_TO_MAXIMIZE(
            () -> DesktopExperienceFlags.ENABLE_DRAG_TO_MAXIMIZE.isTrue()),
    ENABLE_FREEFORM_DISPLAY_LAUNCH_PARAMS(
            () -> DesktopExperienceFlags.ENABLE_FREEFORM_DISPLAY_LAUNCH_PARAMS.isTrue()),
    ENABLE_MODALS_FULLSCREEN_WITH_PERMISSIONS(
            () -> DesktopModeFlags.ENABLE_MODALS_FULLSCREEN_WITH_PERMISSIONS.isTrue()),
    ENABLE_MODALS_FULLSCREEN_WITH_PLATFORM_SIGNATURE(
            () -> DesktopExperienceFlags.ENABLE_MODALS_FULLSCREEN_WITH_PLATFORM_SIGNATURE.isTrue()),
    ENABLE_MULTIPLE_DESKTOPS_BACKEND(
            () -> DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()),
    ENABLE_MULTIPLE_DESKTOPS_FRONTEND(
            () -> DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_FRONTEND.isTrue()),
    ENABLE_OPAQUE_BACKGROUND_FOR_TRANSPARENT_WINDOWS(
            () -> DesktopModeFlags.ENABLE_OPAQUE_BACKGROUND_FOR_TRANSPARENT_WINDOWS.isTrue()),
    ENABLE_PINNING_APP_WITH_CONTEXT_MENU(
            () -> DesktopExperienceFlags.ENABLE_PINNING_APP_WITH_CONTEXT_MENU.isTrue()),
    ENABLE_QUICKSWITCH_DESKTOP_SPLIT_BUGFIX(
            () -> DesktopModeFlags.ENABLE_QUICKSWITCH_DESKTOP_SPLIT_BUGFIX.isTrue()),
    ENABLE_REJECT_HOME_TRANSITION(
            () -> DesktopExperienceFlags.ENABLE_REJECT_HOME_TRANSITION.isTrue()),
    ENABLE_START_LAUNCH_TRANSITION_FROM_TASKBAR_BUGFIX(
            () -> DesktopModeFlags.ENABLE_START_LAUNCH_TRANSITION_FROM_TASKBAR_BUGFIX.isTrue()),
    ENABLE_TASKBAR_RECENTS_LAYOUT_TRANSITION(
            () -> DesktopModeFlags.ENABLE_TASKBAR_RECENTS_LAYOUT_TRANSITION.isTrue()),
    ENABLE_TASKBAR_RECENT_TASKS_THROTTLE_BUGFIX(
            () -> DesktopExperienceFlags.ENABLE_TASKBAR_RECENT_TASKS_THROTTLE_BUGFIX.isTrue()),
    ENTER_DESKTOP_BY_DEFAULT_ON_FREEFORM_DISPLAYS(
            () -> DesktopExperienceFlags.ENTER_DESKTOP_BY_DEFAULT_ON_FREEFORM_DISPLAYS.isTrue());

    private static final int ANDROID_17 = 37;

    private final BooleanSupplier frameworkFlag;

    LegacyDesktopFlags(BooleanSupplier frameworkFlag) {
        this.frameworkFlag = frameworkFlag;
    }

    public boolean isTrue() {
        // These private framework fields were retired. Use the existing disabled path.
        if (Build.VERSION.SDK_INT >= ANDROID_17) {
            return false;
        }
        try {
            return frameworkFlag.getAsBoolean();
        } catch (NoSuchFieldError | NoSuchMethodError | NoClassDefFoundError ignored) {
            // Older Android builds may also lack individual hidden desktop APIs.
            return false;
        }
    }
}
