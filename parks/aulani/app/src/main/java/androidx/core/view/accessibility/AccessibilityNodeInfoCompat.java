package androidx.core.view.accessibility;

import android.R;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class AccessibilityNodeInfoCompat {
    public static final int ACTION_ACCESSIBILITY_FOCUS = 64;
    public static final String ACTION_ARGUMENT_COLUMN_INT = "android.view.accessibility.action.ARGUMENT_COLUMN_INT";
    public static final String ACTION_ARGUMENT_DIRECTION_INT = "androidx.core.view.accessibility.action.ARGUMENT_DIRECTION_INT";
    public static final String ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN";
    public static final String ACTION_ARGUMENT_HTML_ELEMENT_STRING = "ACTION_ARGUMENT_HTML_ELEMENT_STRING";
    public static final String ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT";
    public static final String ACTION_ARGUMENT_MOVE_WINDOW_X = "ACTION_ARGUMENT_MOVE_WINDOW_X";
    public static final String ACTION_ARGUMENT_MOVE_WINDOW_Y = "ACTION_ARGUMENT_MOVE_WINDOW_Y";
    public static final String ACTION_ARGUMENT_PRESS_AND_HOLD_DURATION_MILLIS_INT = "android.view.accessibility.action.ARGUMENT_PRESS_AND_HOLD_DURATION_MILLIS_INT";
    public static final String ACTION_ARGUMENT_PROGRESS_VALUE = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE";
    public static final String ACTION_ARGUMENT_ROW_INT = "android.view.accessibility.action.ARGUMENT_ROW_INT";
    public static final String ACTION_ARGUMENT_SCROLL_AMOUNT_FLOAT = "androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT";
    public static final String ACTION_ARGUMENT_SELECTION_END_INT = "ACTION_ARGUMENT_SELECTION_END_INT";
    public static final String ACTION_ARGUMENT_SELECTION_START_INT = "ACTION_ARGUMENT_SELECTION_START_INT";
    public static final String ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE";
    public static final int ACTION_CLEAR_ACCESSIBILITY_FOCUS = 128;
    public static final int ACTION_CLEAR_FOCUS = 2;
    public static final int ACTION_CLEAR_SELECTION = 8;
    public static final int ACTION_CLICK = 16;
    public static final int ACTION_COLLAPSE = 524288;
    public static final int ACTION_COPY = 16384;
    public static final int ACTION_CUT = 65536;
    public static final int ACTION_DISMISS = 1048576;
    public static final int ACTION_EXPAND = 262144;
    public static final int ACTION_FOCUS = 1;
    public static final int ACTION_LONG_CLICK = 32;
    public static final int ACTION_NEXT_AT_MOVEMENT_GRANULARITY = 256;
    public static final int ACTION_NEXT_HTML_ELEMENT = 1024;
    public static final int ACTION_PASTE = 32768;
    public static final int ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY = 512;
    public static final int ACTION_PREVIOUS_HTML_ELEMENT = 2048;
    public static final int ACTION_SCROLL_BACKWARD = 8192;
    public static final int ACTION_SCROLL_FORWARD = 4096;
    public static final int ACTION_SELECT = 4;
    public static final int ACTION_SET_SELECTION = 131072;
    public static final int ACTION_SET_TEXT = 2097152;
    private static final int BOOLEAN_PROPERTY_ACCESSIBILITY_DATA_SENSITIVE = 64;
    private static final int BOOLEAN_PROPERTY_HAS_REQUEST_INITIAL_ACCESSIBILITY_FOCUS = 32;
    private static final int BOOLEAN_PROPERTY_IS_HEADING = 2;
    private static final int BOOLEAN_PROPERTY_IS_SHOWING_HINT = 4;
    private static final int BOOLEAN_PROPERTY_IS_TEXT_ENTRY_KEY = 8;
    private static final String BOOLEAN_PROPERTY_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";
    private static final int BOOLEAN_PROPERTY_SCREEN_READER_FOCUSABLE = 1;
    private static final int BOOLEAN_PROPERTY_SUPPORTS_GRANULAR_SCROLLING = 67108864;
    private static final int BOOLEAN_PROPERTY_TEXT_SELECTABLE = 8388608;
    private static final String BOUNDS_IN_WINDOW_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY";
    private static final String CHECKED_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.CHECKED_KEY";
    private static final String CONTAINER_TITLE_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY";
    private static final String EXPANDED_STATE_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.EXPANDED_STATE_KEY";
    public static final String EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH";
    public static final int EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH = 20000;
    public static final String EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX";
    public static final String EXTRA_DATA_TEXT_CHARACTER_LOCATION_IN_WINDOW_KEY = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_IN_WINDOW_KEY";
    public static final String EXTRA_DATA_TEXT_CHARACTER_LOCATION_KEY = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY";
    public static final int FLAG_PREFETCH_ANCESTORS = 1;
    public static final int FLAG_PREFETCH_DESCENDANTS_BREADTH_FIRST = 16;
    public static final int FLAG_PREFETCH_DESCENDANTS_DEPTH_FIRST = 8;
    public static final int FLAG_PREFETCH_DESCENDANTS_HYBRID = 4;
    public static final int FLAG_PREFETCH_SIBLINGS = 2;
    public static final int FLAG_PREFETCH_UNINTERRUPTIBLE = 32;
    public static final int FOCUS_ACCESSIBILITY = 2;
    public static final int FOCUS_INPUT = 1;
    private static final String HINT_TEXT_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";
    private static final String IS_REQUIRED_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY";
    public static final int MAX_NUMBER_OF_PREFETCHED_NODES = 50;
    private static final String MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY";
    public static final int MOVEMENT_GRANULARITY_CHARACTER = 1;
    public static final int MOVEMENT_GRANULARITY_LINE = 4;
    public static final int MOVEMENT_GRANULARITY_PAGE = 16;
    public static final int MOVEMENT_GRANULARITY_PARAGRAPH = 8;
    public static final int MOVEMENT_GRANULARITY_WORD = 2;
    private static final String PANE_TITLE_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";
    private static final String ROLE_DESCRIPTION_KEY = "AccessibilityNodeInfo.roleDescription";
    private static final String SPANS_ACTION_ID_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY";
    private static final String SPANS_END_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";
    private static final String SPANS_FLAGS_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";
    private static final String SPANS_ID_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";
    private static final String SPANS_START_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";
    private static final String STATE_DESCRIPTION_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY";
    private static final String SUPPLEMENTAL_DESCRIPTION_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SUPPLEMENTAL_DESCRIPTION_KEY";
    private static final String TOOLTIP_TEXT_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";
    private static final String UNIQUE_ID_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY";
    private static int sClickableSpanId;
    private final AccessibilityNodeInfo mInfo;
    public int mParentVirtualDescendantId;
    private int mVirtualDescendantId;

    public static class AccessibilityActionCompat {
        public static final AccessibilityActionCompat ACTION_ACCESSIBILITY_FOCUS = null;
        public static final AccessibilityActionCompat ACTION_CLEAR_ACCESSIBILITY_FOCUS = null;
        public static final AccessibilityActionCompat ACTION_CLEAR_FOCUS = null;
        public static final AccessibilityActionCompat ACTION_CLEAR_SELECTION = null;
        public static final AccessibilityActionCompat ACTION_CLICK = null;
        public static final AccessibilityActionCompat ACTION_COLLAPSE = null;
        public static final AccessibilityActionCompat ACTION_CONTEXT_CLICK = null;
        public static final AccessibilityActionCompat ACTION_COPY = null;
        public static final AccessibilityActionCompat ACTION_CUT = null;
        public static final AccessibilityActionCompat ACTION_DISMISS = null;
        public static final AccessibilityActionCompat ACTION_DRAG_CANCEL = null;
        public static final AccessibilityActionCompat ACTION_DRAG_DROP = null;
        public static final AccessibilityActionCompat ACTION_DRAG_START = null;
        public static final AccessibilityActionCompat ACTION_EXPAND = null;
        public static final AccessibilityActionCompat ACTION_FOCUS = null;
        public static final AccessibilityActionCompat ACTION_HIDE_TOOLTIP = null;
        public static final AccessibilityActionCompat ACTION_IME_ENTER = null;
        public static final AccessibilityActionCompat ACTION_LONG_CLICK = null;
        public static final AccessibilityActionCompat ACTION_MOVE_WINDOW = null;
        public static final AccessibilityActionCompat ACTION_NEXT_AT_MOVEMENT_GRANULARITY = null;
        public static final AccessibilityActionCompat ACTION_NEXT_HTML_ELEMENT = null;
        public static final AccessibilityActionCompat ACTION_PAGE_DOWN = null;
        public static final AccessibilityActionCompat ACTION_PAGE_LEFT = null;
        public static final AccessibilityActionCompat ACTION_PAGE_RIGHT = null;
        public static final AccessibilityActionCompat ACTION_PAGE_UP = null;
        public static final AccessibilityActionCompat ACTION_PASTE = null;
        public static final AccessibilityActionCompat ACTION_PRESS_AND_HOLD = null;
        public static final AccessibilityActionCompat ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY = null;
        public static final AccessibilityActionCompat ACTION_PREVIOUS_HTML_ELEMENT = null;
        public static final AccessibilityActionCompat ACTION_SCROLL_BACKWARD = null;
        public static final AccessibilityActionCompat ACTION_SCROLL_DOWN = null;
        public static final AccessibilityActionCompat ACTION_SCROLL_FORWARD = null;
        public static final AccessibilityActionCompat ACTION_SCROLL_IN_DIRECTION = null;
        public static final AccessibilityActionCompat ACTION_SCROLL_LEFT = null;
        public static final AccessibilityActionCompat ACTION_SCROLL_RIGHT = null;
        public static final AccessibilityActionCompat ACTION_SCROLL_TO_POSITION = null;
        public static final AccessibilityActionCompat ACTION_SCROLL_UP = null;
        public static final AccessibilityActionCompat ACTION_SELECT = null;
        public static final AccessibilityActionCompat ACTION_SET_PROGRESS = null;
        public static final AccessibilityActionCompat ACTION_SET_SELECTION = null;
        public static final AccessibilityActionCompat ACTION_SET_TEXT = null;
        public static final AccessibilityActionCompat ACTION_SHOW_ON_SCREEN = null;
        public static final AccessibilityActionCompat ACTION_SHOW_TEXT_SUGGESTIONS = null;
        public static final AccessibilityActionCompat ACTION_SHOW_TOOLTIP = null;
        private static final String TAG = "A11yActionCompat";
        final Object mAction;
        protected final AccessibilityViewCommand mCommand;
        private final int mId;
        private final Class<? extends AccessibilityViewCommand.CommandArguments> mViewCommandArgumentClass;

        static {
            AccessibilityNodeInfo.AccessibilityAction r2 = null;
            ACTION_FOCUS = new AccessibilityActionCompat(1, null);
            ACTION_CLEAR_FOCUS = new AccessibilityActionCompat(2, null);
            ACTION_SELECT = new AccessibilityActionCompat(4, null);
            ACTION_CLEAR_SELECTION = new AccessibilityActionCompat(8, null);
            ACTION_CLICK = new AccessibilityActionCompat(16, null);
            ACTION_LONG_CLICK = new AccessibilityActionCompat(32, null);
            ACTION_ACCESSIBILITY_FOCUS = new AccessibilityActionCompat(64, null);
            ACTION_CLEAR_ACCESSIBILITY_FOCUS = new AccessibilityActionCompat(128, null);
            ACTION_NEXT_AT_MOVEMENT_GRANULARITY = new AccessibilityActionCompat(256, null, AccessibilityViewCommand.MoveAtGranularityArguments.class);
            ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY = new AccessibilityActionCompat(512, null, AccessibilityViewCommand.MoveAtGranularityArguments.class);
            ACTION_NEXT_HTML_ELEMENT = new AccessibilityActionCompat(1024, null, AccessibilityViewCommand.MoveHtmlArguments.class);
            ACTION_PREVIOUS_HTML_ELEMENT = new AccessibilityActionCompat(2048, null, AccessibilityViewCommand.MoveHtmlArguments.class);
            ACTION_SCROLL_FORWARD = new AccessibilityActionCompat(4096, null);
            ACTION_SCROLL_BACKWARD = new AccessibilityActionCompat(8192, null);
            ACTION_COPY = new AccessibilityActionCompat(16384, null);
            ACTION_PASTE = new AccessibilityActionCompat(32768, null);
            ACTION_CUT = new AccessibilityActionCompat(65536, null);
            ACTION_SET_SELECTION = new AccessibilityActionCompat(131072, null, AccessibilityViewCommand.SetSelectionArguments.class);
            ACTION_EXPAND = new AccessibilityActionCompat(262144, null);
            ACTION_COLLAPSE = new AccessibilityActionCompat(524288, null);
            ACTION_DISMISS = new AccessibilityActionCompat(1048576, null);
            ACTION_SET_TEXT = new AccessibilityActionCompat(2097152, null, AccessibilityViewCommand.SetTextArguments.class);
            ACTION_SHOW_ON_SCREEN = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            ACTION_SCROLL_TO_POSITION = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, AccessibilityViewCommand.ScrollToPositionArguments.class);
            ACTION_SCROLL_UP = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            ACTION_SCROLL_LEFT = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            ACTION_SCROLL_DOWN = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            ACTION_SCROLL_RIGHT = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            ACTION_PAGE_UP = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null, null, null);
            ACTION_PAGE_DOWN = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null, null, null);
            ACTION_PAGE_LEFT = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null, null, null);
            ACTION_PAGE_RIGHT = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null, null, null);
            ACTION_CONTEXT_CLICK = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            ACTION_SET_PROGRESS = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, AccessibilityViewCommand.SetProgressArguments.class);
            ACTION_MOVE_WINDOW = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, AccessibilityViewCommand.MoveWindowArguments.class);
            ACTION_SHOW_TOOLTIP = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null, null, null);
            ACTION_HIDE_TOOLTIP = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null, null, null);
            ACTION_PRESS_AND_HOLD = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD, R.id.accessibilityActionPressAndHold, null, null, null);
            ACTION_IME_ENTER = new AccessibilityActionCompat(AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER, R.id.accessibilityActionImeEnter, null, null, null);
            if (Build.VERSION.SDK_INT < 32) goto L5;
            AccessibilityNodeInfo.AccessibilityAction r9 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START;
        L6:
            ACTION_DRAG_START = new AccessibilityActionCompat(r9, R.id.accessibilityActionDragStart, null, null, null);
            if (Build.VERSION.SDK_INT < 32) goto L9;
            AccessibilityNodeInfo.AccessibilityAction r10 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
        L10:
            ACTION_DRAG_DROP = new AccessibilityActionCompat(r10, R.id.accessibilityActionDragDrop, null, null, null);
            if (Build.VERSION.SDK_INT < 32) goto L13;
            AccessibilityNodeInfo.AccessibilityAction r4 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
        L14:
            ACTION_DRAG_CANCEL = new AccessibilityActionCompat(r4, R.id.accessibilityActionDragCancel, null, null, null);
            if (Build.VERSION.SDK_INT < 33) goto L17;
            AccessibilityNodeInfo.AccessibilityAction r5 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
        L18:
            ACTION_SHOW_TEXT_SUGGESTIONS = new AccessibilityActionCompat(r5, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            if (Build.VERSION.SDK_INT < 34) goto L21;
            r2 = Api34Impl.getActionScrollInDirection();
        L21:
            ACTION_SCROLL_IN_DIRECTION = new AccessibilityActionCompat(r2, R.id.accessibilityActionScrollInDirection, null, null, null);
            return;
        L17:
            r5 = null;
            goto L18
        L13:
            r4 = null;
            goto L14
        L9:
            r10 = null;
            goto L10
        L5:
            r9 = null;
            goto L6
        }

        public AccessibilityActionCompat(int r7, CharSequence r8) {
            this(null, r7, r8, null, null);
        }

        public AccessibilityActionCompat(int r7, CharSequence r8, AccessibilityViewCommand r9) {
            this(null, r7, r8, r9, null);
        }

        AccessibilityActionCompat(Object r7) {
            this(r7, 0, null, null, null);
        }

        private AccessibilityActionCompat(int r7, CharSequence r8, Class<? extends AccessibilityViewCommand.CommandArguments> r9) {
            this(null, r7, r8, null, r9);
        }

        AccessibilityActionCompat(Object r1, int r2, CharSequence r3, AccessibilityViewCommand r4, Class<? extends AccessibilityViewCommand.CommandArguments> r5) {
            this.mId = r2;
            this.mCommand = r4;
            if (r1 != null) goto L5;
            this.mAction = new AccessibilityNodeInfo.AccessibilityAction(r2, r3);
        L6:
            this.mViewCommandArgumentClass = r5;
            return;
        L5:
            this.mAction = r1;
            goto L6
        }

        public int getId() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.mAction).getId();
        }

        public CharSequence getLabel() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.mAction).getLabel();
        }

        public boolean perform(View r5, Bundle r6) {
            if (this.mCommand == null) goto L19;
            Class<? extends AccessibilityViewCommand.CommandArguments> r0 = this.mViewCommandArgumentClass;
            AccessibilityViewCommand.CommandArguments r2 = null;
            if (r0 == null) goto L18;
            AccessibilityViewCommand.CommandArguments r1 = r0.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L11
            r1.setBundle(r6);     // Catch: Exception -> L9
            r2 = r1;
        L9:
            e = e;
            r2 = r1;
        L12:
            Class<? extends AccessibilityViewCommand.CommandArguments> r3 = this.mViewCommandArgumentClass;
            if (r3 != null) goto L15;
            String r4 = "null";
        L16:
            Log.e(TAG, "Failed to execute command with argument class ViewCommandArgument: " + r4, e);
            goto L18
        L15:
            r4 = r3.getName();
        L11:
            e = e;
        L18:
            return this.mCommand.perform(r5, r2);
        L19:
            return false;
        }

        public AccessibilityActionCompat createReplacementAction(CharSequence r7, AccessibilityViewCommand r8) {
            return new AccessibilityActionCompat(null, this.mId, r7, r8, this.mViewCommandArgumentClass);
        }

        public int hashCode() {
            Object r0 = this.mAction;
            if (r0 != null) goto L5;
            return 0;
        L5:
            return r0.hashCode();
        }

        public boolean equals(Object r3) {
            if (r3 != null) goto L6;
            return false;
        L6:
            if ((r3 instanceof AccessibilityActionCompat) == true) goto L8;
            return false;
        L8:
            AccessibilityActionCompat r4 = (AccessibilityActionCompat) r3;
            Object r2 = this.mAction;
            if (r2 != null) goto L14;
            if (r4.mAction == null) goto L16;
            return false;
        L16:
            return true;
        L14:
            if (r2.equals(r4.mAction) == true) goto L18;
            return false;
        L18:
            return true;
        }

        public String toString() {
            StringBuilder r0 = new StringBuilder("AccessibilityActionCompat: ");
            String r1 = AccessibilityNodeInfoCompat.getActionSymbolicName(this.mId);
            if (r1.equals("ACTION_UNKNOWN") == true) goto L5;
        L7:
            r0.append(r1);
            return r0.toString();
        L5:
            if (getLabel() == null) goto L7;
            r1 = getLabel().toString();
            goto L7
        }
    }

    private static class Api30Impl {
        private Api30Impl() {
        }

        public static void setStateDescription(AccessibilityNodeInfo r0, CharSequence r1) {
            r0.setStateDescription(r1);
        }

        public static CharSequence getStateDescription(AccessibilityNodeInfo r0) {
            return r0.getStateDescription();
        }

        public static Object createRangeInfo(int r1, float r2, float r3, float r4) {
            return new AccessibilityNodeInfo.RangeInfo(r1, r2, r3, r4);
        }
    }

    private static class Api33Impl {
        private Api33Impl() {
        }

        public static AccessibilityNodeInfo.ExtraRenderingInfo getExtraRenderingInfo(AccessibilityNodeInfo r0) {
            return r0.getExtraRenderingInfo();
        }

        public static boolean isTextSelectable(AccessibilityNodeInfo r0) {
            return r0.isTextSelectable();
        }

        public static void setTextSelectable(AccessibilityNodeInfo r0, boolean r1) {
            r0.setTextSelectable(r1);
        }

        public static CollectionItemInfoCompat buildCollectionItemInfoCompat(boolean r2, int r3, int r4, int r5, int r6, boolean r7, String r8, String r9) {
            return new CollectionItemInfoCompat(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(r2).setColumnIndex(r3).setRowIndex(r4).setColumnSpan(r5).setRowSpan(r6).setSelected(r7).setRowTitle(r8).setColumnTitle(r9).build());
        }

        public static AccessibilityNodeInfoCompat getChild(AccessibilityNodeInfo r0, int r1, int r2) {
            return AccessibilityNodeInfoCompat.wrapNonNullInstance(r0.getChild(r1, r2));
        }

        public static AccessibilityNodeInfoCompat getParent(AccessibilityNodeInfo r0, int r1) {
            return AccessibilityNodeInfoCompat.wrapNonNullInstance(r0.getParent(r1));
        }

        public static String getUniqueId(AccessibilityNodeInfo r0) {
            return r0.getUniqueId();
        }

        public static void setUniqueId(AccessibilityNodeInfo r0, String r1) {
            r0.setUniqueId(r1);
        }

        public static String getCollectionItemRowTitle(Object r0) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) r0).getRowTitle();
        }

        public static String getCollectionItemColumnTitle(Object r0) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) r0).getColumnTitle();
        }
    }

    private static class Api34Impl {
        private Api34Impl() {
        }

        public static boolean isAccessibilityDataSensitive(AccessibilityNodeInfo r0) {
            return r0.isAccessibilityDataSensitive();
        }

        public static void setAccessibilityDataSensitive(AccessibilityNodeInfo r0, boolean r1) {
            r0.setAccessibilityDataSensitive(r1);
        }

        public static CharSequence getContainerTitle(AccessibilityNodeInfo r0) {
            return r0.getContainerTitle();
        }

        public static void setContainerTitle(AccessibilityNodeInfo r0, CharSequence r1) {
            r0.setContainerTitle(r1);
        }

        public static void getBoundsInWindow(AccessibilityNodeInfo r0, Rect r1) {
            r0.getBoundsInWindow(r1);
        }

        public static void setBoundsInWindow(AccessibilityNodeInfo r0, Rect r1) {
            r0.setBoundsInWindow(r1);
        }

        public static boolean hasRequestInitialAccessibilityFocus(AccessibilityNodeInfo r0) {
            return r0.hasRequestInitialAccessibilityFocus();
        }

        public static void setRequestInitialAccessibilityFocus(AccessibilityNodeInfo r0, boolean r1) {
            r0.setRequestInitialAccessibilityFocus(r1);
        }

        public static long getMinDurationBetweenContentChangeMillis(AccessibilityNodeInfo r2) {
            return r2.getMinDurationBetweenContentChanges().toMillis();
        }

        public static void setMinDurationBetweenContentChangeMillis(AccessibilityNodeInfo r0, long r1) {
            r0.setMinDurationBetweenContentChanges(Duration.ofMillis(r1));
        }

        public static void setQueryFromAppProcessEnabled(AccessibilityNodeInfo r0, View r1, boolean r2) {
            r0.setQueryFromAppProcessEnabled(r1, r2);
        }

        public static AccessibilityNodeInfo.AccessibilityAction getActionScrollInDirection() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }
    }

    private static class Api35Impl {
        private Api35Impl() {
        }

        public static int getItemCount(Object r0) {
            return ((AccessibilityNodeInfo.CollectionInfo) r0).getItemCount();
        }

        public static int getImportantForAccessibilityItemCount(Object r0) {
            return ((AccessibilityNodeInfo.CollectionInfo) r0).getImportantForAccessibilityItemCount();
        }

        public static CollectionInfoCompat buildCollectionInfoCompat(int r2, int r3, boolean r4, int r5, int r6, int r7) {
            return new CollectionInfoCompat(new AccessibilityNodeInfo.CollectionInfo.Builder().setRowCount(r2).setColumnCount(r3).setHierarchical(r4).setSelectionMode(r5).setItemCount(r6).setImportantForAccessibilityItemCount(r7).build());
        }
    }

    private static class Api36Impl {
        static /* synthetic */ int access$000(AccessibilityNodeInfo r0) {
            return getChecked(r0);
        }

        static /* synthetic */ void access$100(AccessibilityNodeInfo r0, int r1) {
            setChecked(r0, r1);
        }

        static /* synthetic */ void access$200(AccessibilityNodeInfo r0, View r1, int r2) {
            addLabeledBy(r0, r1, r2);
        }

        static /* synthetic */ List access$300(AccessibilityNodeInfo r0) {
            return getLabeledByList(r0);
        }

        static /* synthetic */ boolean access$400(AccessibilityNodeInfo r0, View r1, int r2) {
            return removeLabeledBy(r0, r1, r2);
        }

        private Api36Impl() {
        }

        public static int getExpandedState(AccessibilityNodeInfo r0) {
            return r0.getExpandedState();
        }

        public static void setExpandedState(AccessibilityNodeInfo r0, int r1) {
            r0.setExpandedState(r1);
        }

        public static boolean isFieldRequired(AccessibilityNodeInfo r0) {
            return r0.isFieldRequired();
        }

        public static void setFieldRequired(AccessibilityNodeInfo r0, boolean r1) {
            r0.setFieldRequired(r1);
        }

        public static CharSequence getSupplementalDescription(AccessibilityNodeInfo r0) {
            return r0.getSupplementalDescription();
        }

        public static void setSupplementalDescription(AccessibilityNodeInfo r0, CharSequence r1) {
            r0.setSupplementalDescription(r1);
        }

        private static int getChecked(AccessibilityNodeInfo r0) {
            return r0.getChecked();
        }

        private static void setChecked(AccessibilityNodeInfo r0, int r1) {
            r0.setChecked(r1);
        }

        private static void addLabeledBy(AccessibilityNodeInfo r0, View r1, int r2) {
            r0.addLabeledBy(r1, r2);
        }

        private static List<AccessibilityNodeInfoCompat> getLabeledByList(AccessibilityNodeInfo r2) {
            List r3 = r2.getLabeledByList();
            ArrayList r0 = new ArrayList(r3.size());
            Iterator r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            r0.add(AccessibilityNodeInfoCompat.wrap((AccessibilityNodeInfo) r4.next()));
            goto L4
        L6:
            return r0;
        }

        private static boolean removeLabeledBy(AccessibilityNodeInfo r0, View r1, int r2) {
            return r0.removeLabeledBy(r1, r2);
        }
    }

    public static class CollectionInfoCompat {
        public static final int SELECTION_MODE_MULTIPLE = 2;
        public static final int SELECTION_MODE_NONE = 0;
        public static final int SELECTION_MODE_SINGLE = 1;
        public static final int UNDEFINED = -1;
        final Object mInfo;

        public static final class Builder {
            private int mColumnCount;
            private boolean mHierarchical;
            private int mImportantForAccessibilityItemCount;
            private int mItemCount;
            private int mRowCount;
            private int mSelectionMode;

            public Builder() {
                this.mRowCount = 0;
                this.mColumnCount = 0;
                this.mHierarchical = false;
                this.mItemCount = -1;
                this.mImportantForAccessibilityItemCount = -1;
            }

            public Builder setRowCount(int r1) {
                this.mRowCount = r1;
                return this;
            }

            public Builder setColumnCount(int r1) {
                this.mColumnCount = r1;
                return this;
            }

            public Builder setHierarchical(boolean r1) {
                this.mHierarchical = r1;
                return this;
            }

            public Builder setSelectionMode(int r1) {
                this.mSelectionMode = r1;
                return this;
            }

            public Builder setItemCount(int r1) {
                this.mItemCount = r1;
                return this;
            }

            public Builder setImportantForAccessibilityItemCount(int r1) {
                this.mImportantForAccessibilityItemCount = r1;
                return this;
            }

            public CollectionInfoCompat build() {
                if (Build.VERSION.SDK_INT < 35) goto L7;
                return Api35Impl.buildCollectionInfoCompat(this.mRowCount, this.mColumnCount, this.mHierarchical, this.mSelectionMode, this.mItemCount, this.mImportantForAccessibilityItemCount);
            L7:
                return CollectionInfoCompat.obtain(this.mRowCount, this.mColumnCount, this.mHierarchical, this.mSelectionMode);
            }
        }

        public static CollectionInfoCompat obtain(int r1, int r2, boolean r3, int r4) {
            return new CollectionInfoCompat(AccessibilityNodeInfo.CollectionInfo.obtain(r1, r2, r3, r4));
        }

        public static CollectionInfoCompat obtain(int r1, int r2, boolean r3) {
            return new CollectionInfoCompat(AccessibilityNodeInfo.CollectionInfo.obtain(r1, r2, r3));
        }

        CollectionInfoCompat(Object r1) {
            this.mInfo = r1;
        }

        public int getColumnCount() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.mInfo).getColumnCount();
        }

        public int getRowCount() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.mInfo).getRowCount();
        }

        public boolean isHierarchical() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.mInfo).isHierarchical();
        }

        public int getSelectionMode() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.mInfo).getSelectionMode();
        }

        public int getItemCount() {
            if (Build.VERSION.SDK_INT >= 35) goto L5;
            return -1;
        L5:
            return Api35Impl.getItemCount(this.mInfo);
        }

        public int getImportantForAccessibilityItemCount() {
            if (Build.VERSION.SDK_INT >= 35) goto L5;
            return -1;
        L5:
            return Api35Impl.getImportantForAccessibilityItemCount(this.mInfo);
        }
    }

    public static class CollectionItemInfoCompat {
        final Object mInfo;

        public static final class Builder {
            private int mColumnIndex;
            private int mColumnSpan;
            private String mColumnTitle;
            private boolean mHeading;
            private int mRowIndex;
            private int mRowSpan;
            private String mRowTitle;
            private boolean mSelected;

            public Builder() {
            }

            public Builder setHeading(boolean r1) {
                this.mHeading = r1;
                return this;
            }

            public Builder setColumnIndex(int r1) {
                this.mColumnIndex = r1;
                return this;
            }

            public Builder setRowIndex(int r1) {
                this.mRowIndex = r1;
                return this;
            }

            public Builder setColumnSpan(int r1) {
                this.mColumnSpan = r1;
                return this;
            }

            public Builder setRowSpan(int r1) {
                this.mRowSpan = r1;
                return this;
            }

            public Builder setSelected(boolean r1) {
                this.mSelected = r1;
                return this;
            }

            public Builder setRowTitle(String r1) {
                this.mRowTitle = r1;
                return this;
            }

            public Builder setColumnTitle(String r1) {
                this.mColumnTitle = r1;
                return this;
            }

            public CollectionItemInfoCompat build() {
                if (Build.VERSION.SDK_INT < 33) goto L7;
                return Api33Impl.buildCollectionItemInfoCompat(this.mHeading, this.mColumnIndex, this.mRowIndex, this.mColumnSpan, this.mRowSpan, this.mSelected, this.mRowTitle, this.mColumnTitle);
            L7:
                return new CollectionItemInfoCompat(AccessibilityNodeInfo.CollectionItemInfo.obtain(this.mRowIndex, this.mRowSpan, this.mColumnIndex, this.mColumnSpan, this.mHeading, this.mSelected));
            }
        }

        public static CollectionItemInfoCompat obtain(int r1, int r2, int r3, int r4, boolean r5, boolean r6) {
            return new CollectionItemInfoCompat(AccessibilityNodeInfo.CollectionItemInfo.obtain(r1, r2, r3, r4, r5, r6));
        }

        public static CollectionItemInfoCompat obtain(int r1, int r2, int r3, int r4, boolean r5) {
            return new CollectionItemInfoCompat(AccessibilityNodeInfo.CollectionItemInfo.obtain(r1, r2, r3, r4, r5));
        }

        CollectionItemInfoCompat(Object r1) {
            this.mInfo = r1;
        }

        public int getColumnIndex() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.mInfo).getColumnIndex();
        }

        public int getColumnSpan() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.mInfo).getColumnSpan();
        }

        public int getRowIndex() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.mInfo).getRowIndex();
        }

        public int getRowSpan() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.mInfo).getRowSpan();
        }

        @Deprecated
        public boolean isHeading() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.mInfo).isHeading();
        }

        public boolean isSelected() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.mInfo).isSelected();
        }

        public String getRowTitle() {
            if (Build.VERSION.SDK_INT >= 33) goto L5;
            return null;
        L5:
            return Api33Impl.getCollectionItemRowTitle(this.mInfo);
        }

        public String getColumnTitle() {
            if (Build.VERSION.SDK_INT >= 33) goto L5;
            return null;
        L5:
            return Api33Impl.getCollectionItemColumnTitle(this.mInfo);
        }
    }

    public static class RangeInfoCompat {
        public static final int RANGE_TYPE_FLOAT = 1;
        public static final int RANGE_TYPE_INT = 0;
        public static final int RANGE_TYPE_PERCENT = 2;
        final Object mInfo;

        public static RangeInfoCompat obtain(int r1, float r2, float r3, float r4) {
            return new RangeInfoCompat(AccessibilityNodeInfo.RangeInfo.obtain(r1, r2, r3, r4));
        }

        RangeInfoCompat(Object r1) {
            this.mInfo = r1;
        }

        public RangeInfoCompat(int r1, float r2, float r3, float r4) {
            this.mInfo = Api30Impl.createRangeInfo(r1, r2, r3, r4);
        }

        public float getCurrent() {
            return ((AccessibilityNodeInfo.RangeInfo) this.mInfo).getCurrent();
        }

        public float getMax() {
            return ((AccessibilityNodeInfo.RangeInfo) this.mInfo).getMax();
        }

        public float getMin() {
            return ((AccessibilityNodeInfo.RangeInfo) this.mInfo).getMin();
        }

        public int getType() {
            return ((AccessibilityNodeInfo.RangeInfo) this.mInfo).getType();
        }
    }

    public static final class TouchDelegateInfoCompat {
        final AccessibilityNodeInfo.TouchDelegateInfo mInfo;

        public TouchDelegateInfoCompat(Map<Region, View> r2) {
            this.mInfo = new AccessibilityNodeInfo.TouchDelegateInfo(r2);
        }

        TouchDelegateInfoCompat(AccessibilityNodeInfo.TouchDelegateInfo r1) {
            this.mInfo = r1;
        }

        public int getRegionCount() {
            return this.mInfo.getRegionCount();
        }

        public Region getRegionAt(int r1) {
            return this.mInfo.getRegionAt(r1);
        }

        public AccessibilityNodeInfoCompat getTargetForRegion(Region r1) {
            AccessibilityNodeInfo r0 = this.mInfo.getTargetForRegion(r1);
            if (r0 != null) goto L5;
            return null;
        L5:
            return AccessibilityNodeInfoCompat.wrap(r0);
        }
    }

    static {
    }

    public void addSpansToExtras(CharSequence r1, View r2) {
    }

    @Deprecated
    public void recycle() {
    }

    static AccessibilityNodeInfoCompat wrapNonNullInstance(Object r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return new AccessibilityNodeInfoCompat(r1);
    }

    @Deprecated
    public AccessibilityNodeInfoCompat(Object r2) {
        this.mParentVirtualDescendantId = -1;
        this.mVirtualDescendantId = -1;
        this.mInfo = (AccessibilityNodeInfo) r2;
    }

    private AccessibilityNodeInfoCompat(AccessibilityNodeInfo r2) {
        this.mParentVirtualDescendantId = -1;
        this.mVirtualDescendantId = -1;
        this.mInfo = r2;
    }

    public static AccessibilityNodeInfoCompat wrap(AccessibilityNodeInfo r1) {
        return new AccessibilityNodeInfoCompat(r1);
    }

    public AccessibilityNodeInfo unwrap() {
        return this.mInfo;
    }

    @Deprecated
    public Object getInfo() {
        return this.mInfo;
    }

    public static AccessibilityNodeInfoCompat obtain(View r0) {
        return wrap(AccessibilityNodeInfo.obtain(r0));
    }

    public static AccessibilityNodeInfoCompat obtain(View r0, int r1) {
        return wrapNonNullInstance(AccessibilityNodeInfo.obtain(r0, r1));
    }

    public static AccessibilityNodeInfoCompat obtain() {
        return wrap(AccessibilityNodeInfo.obtain());
    }

    public static AccessibilityNodeInfoCompat obtain(AccessibilityNodeInfoCompat r0) {
        return wrap(AccessibilityNodeInfo.obtain(r0.mInfo));
    }

    public void setSource(View r2) {
        this.mVirtualDescendantId = -1;
        this.mInfo.setSource(r2);
    }

    public void setSource(View r1, int r2) {
        this.mVirtualDescendantId = r2;
        this.mInfo.setSource(r1, r2);
    }

    public AccessibilityNodeInfoCompat findFocus(int r1) {
        return wrapNonNullInstance(this.mInfo.findFocus(r1));
    }

    public AccessibilityNodeInfoCompat focusSearch(int r1) {
        return wrapNonNullInstance(this.mInfo.focusSearch(r1));
    }

    public int getWindowId() {
        return this.mInfo.getWindowId();
    }

    public int getChildCount() {
        return this.mInfo.getChildCount();
    }

    public AccessibilityNodeInfoCompat getChild(int r1) {
        return wrapNonNullInstance(this.mInfo.getChild(r1));
    }

    public AccessibilityNodeInfoCompat getChild(int r3, int r4) {
        if (Build.VERSION.SDK_INT < 33) goto L7;
        return Api33Impl.getChild(this.mInfo, r3, r4);
    L7:
        return getChild(r3);
    }

    public void addChild(View r1) {
        this.mInfo.addChild(r1);
    }

    public void addChild(View r1, int r2) {
        this.mInfo.addChild(r1, r2);
    }

    public boolean removeChild(View r1) {
        return this.mInfo.removeChild(r1);
    }

    public boolean removeChild(View r1, int r2) {
        return this.mInfo.removeChild(r1, r2);
    }

    @Deprecated
    public int getActions() {
        return this.mInfo.getActions();
    }

    public void addAction(int r1) {
        this.mInfo.addAction(r1);
    }

    private List<Integer> extrasIntList(String r2) {
        ArrayList<Integer> r0 = this.mInfo.getExtras().getIntegerArrayList(r2);
        if (r0 != null) goto L6;
        ArrayList<Integer> r1 = new ArrayList();
        this.mInfo.getExtras().putIntegerArrayList(r2, r1);
        return r1;
    L6:
        return r0;
    }

    public void addAction(AccessibilityActionCompat r1) {
        this.mInfo.addAction((AccessibilityNodeInfo.AccessibilityAction) r1.mAction);
    }

    public boolean removeAction(AccessibilityActionCompat r1) {
        return this.mInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) r1.mAction);
    }

    public boolean performAction(int r1) {
        return this.mInfo.performAction(r1);
    }

    public boolean performAction(int r1, Bundle r2) {
        return this.mInfo.performAction(r1, r2);
    }

    public void setMovementGranularities(int r1) {
        this.mInfo.setMovementGranularities(r1);
    }

    public int getMovementGranularities() {
        return this.mInfo.getMovementGranularities();
    }

    public int getExpandedState() {
        if (Build.VERSION.SDK_INT < 36) goto L7;
        return Api36Impl.getExpandedState(this.mInfo);
    L7:
        return this.mInfo.getExtras().getInt(EXPANDED_STATE_KEY, 0);
    }

    public void setExpandedState(int r3) {
        if (Build.VERSION.SDK_INT < 36) goto L6;
        Api36Impl.setExpandedState(this.mInfo, r3);
        return;
    L6:
        this.mInfo.getExtras().putInt(EXPANDED_STATE_KEY, r3);
    }

    public List<AccessibilityNodeInfoCompat> findAccessibilityNodeInfosByText(String r4) {
        ArrayList r0 = new ArrayList();
        List<AccessibilityNodeInfo> r3 = this.mInfo.findAccessibilityNodeInfosByText(r4);
        int r5 = r3.size();
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        r0.add(wrap(r3.get(r1)));
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    public AccessibilityNodeInfoCompat getParent() {
        return wrapNonNullInstance(this.mInfo.getParent());
    }

    public AccessibilityNodeInfoCompat getParent(int r3) {
        if (Build.VERSION.SDK_INT < 33) goto L7;
        return Api33Impl.getParent(this.mInfo, r3);
    L7:
        return getParent();
    }

    public void setParent(View r2) {
        this.mParentVirtualDescendantId = -1;
        this.mInfo.setParent(r2);
    }

    public void setParent(View r1, int r2) {
        this.mParentVirtualDescendantId = r2;
        this.mInfo.setParent(r1, r2);
    }

    @Deprecated
    public void getBoundsInParent(Rect r1) {
        this.mInfo.getBoundsInParent(r1);
    }

    @Deprecated
    public void setBoundsInParent(Rect r1) {
        this.mInfo.setBoundsInParent(r1);
    }

    public void getBoundsInScreen(Rect r1) {
        this.mInfo.getBoundsInScreen(r1);
    }

    public void setBoundsInScreen(Rect r1) {
        this.mInfo.setBoundsInScreen(r1);
    }

    public void getBoundsInWindow(Rect r4) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.getBoundsInWindow(this.mInfo, r4);
        return;
    L6:
        Rect r3 = (Rect) this.mInfo.getExtras().getParcelable(BOUNDS_IN_WINDOW_KEY);
        if (r3 == null) goto L10;
        r4.set(r3.left, r3.top, r3.right, r3.bottom);
        return;
    }

    public void setBoundsInWindow(Rect r3) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.setBoundsInWindow(this.mInfo, r3);
        return;
    L6:
        this.mInfo.getExtras().putParcelable(BOUNDS_IN_WINDOW_KEY, r3);
    }

    public boolean isCheckable() {
        return this.mInfo.isCheckable();
    }

    public void setCheckable(boolean r1) {
        this.mInfo.setCheckable(r1);
    }

    @Deprecated
    public boolean isChecked() {
        return this.mInfo.isChecked();
    }

    @Deprecated
    public void setChecked(boolean r1) {
        this.mInfo.setChecked(r1);
    }

    public int getChecked() {
        if (Build.VERSION.SDK_INT < 36) goto L7;
        return Api36Impl.access$000(this.mInfo);
    L7:
        return this.mInfo.getExtras().getInt(CHECKED_KEY, this.mInfo.isChecked() ? 1 : 0);
    }

    public void setChecked(int r3) {
        if (Build.VERSION.SDK_INT < 36) goto L6;
        Api36Impl.access$100(this.mInfo, r3);
        return;
    L6:
        boolean r0 = true;
        if (r3 != 1) goto L9;
    L14:
        AccessibilityNodeInfo r1 = this.mInfo;
        if (r3 == 1) goto L18;
        r0 = false;
    L18:
        r1.setChecked(r0);
        this.mInfo.getExtras().putInt(CHECKED_KEY, r3);
        return;
    L9:
        if (r3 == 2) goto L14;
        if (r3 == 0) goto L14;
        throw new IllegalArgumentException("Unknown checked argument: " + r3);
    }

    public boolean isFieldRequired() {
        if (Build.VERSION.SDK_INT < 36) goto L7;
        return Api36Impl.isFieldRequired(this.mInfo);
    L7:
        return this.mInfo.getExtras().getBoolean(IS_REQUIRED_KEY);
    }

    public void setFieldRequired(boolean r3) {
        if (Build.VERSION.SDK_INT < 36) goto L6;
        Api36Impl.setFieldRequired(this.mInfo, r3);
        return;
    L6:
        this.mInfo.getExtras().putBoolean(IS_REQUIRED_KEY, r3);
    }

    public boolean isFocusable() {
        return this.mInfo.isFocusable();
    }

    public void setFocusable(boolean r1) {
        this.mInfo.setFocusable(r1);
    }

    public boolean isFocused() {
        return this.mInfo.isFocused();
    }

    public void setFocused(boolean r1) {
        this.mInfo.setFocused(r1);
    }

    public boolean isVisibleToUser() {
        return this.mInfo.isVisibleToUser();
    }

    public void setVisibleToUser(boolean r1) {
        this.mInfo.setVisibleToUser(r1);
    }

    public boolean isAccessibilityFocused() {
        return this.mInfo.isAccessibilityFocused();
    }

    public void setAccessibilityFocused(boolean r1) {
        this.mInfo.setAccessibilityFocused(r1);
    }

    public boolean isSelected() {
        return this.mInfo.isSelected();
    }

    public void setSelected(boolean r1) {
        this.mInfo.setSelected(r1);
    }

    public boolean isClickable() {
        return this.mInfo.isClickable();
    }

    public void setClickable(boolean r1) {
        this.mInfo.setClickable(r1);
    }

    public boolean isLongClickable() {
        return this.mInfo.isLongClickable();
    }

    public void setLongClickable(boolean r1) {
        this.mInfo.setLongClickable(r1);
    }

    public boolean isEnabled() {
        return this.mInfo.isEnabled();
    }

    public void setEnabled(boolean r1) {
        this.mInfo.setEnabled(r1);
    }

    public boolean isPassword() {
        return this.mInfo.isPassword();
    }

    public void setPassword(boolean r1) {
        this.mInfo.setPassword(r1);
    }

    public boolean isScrollable() {
        return this.mInfo.isScrollable();
    }

    public void setScrollable(boolean r1) {
        this.mInfo.setScrollable(r1);
    }

    public boolean isGranularScrollingSupported() {
        return getBooleanProperty(67108864);
    }

    public void setGranularScrollingSupported(boolean r2) {
        setBooleanProperty(67108864, r2);
    }

    public boolean isTextSelectable() {
        if (Build.VERSION.SDK_INT < 33) goto L7;
        return Api33Impl.isTextSelectable(this.mInfo);
    L7:
        return getBooleanProperty(8388608);
    }

    public void setTextSelectable(boolean r3) {
        if (Build.VERSION.SDK_INT < 33) goto L6;
        Api33Impl.setTextSelectable(this.mInfo, r3);
        return;
    L6:
        setBooleanProperty(8388608, r3);
    }

    public long getMinDurationBetweenContentChangesMillis() {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.getMinDurationBetweenContentChangeMillis(this.mInfo);
    L7:
        return this.mInfo.getExtras().getLong(MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY);
    }

    public void setMinDurationBetweenContentChangesMillis(long r3) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.setMinDurationBetweenContentChangeMillis(this.mInfo, r3);
        return;
    L6:
        this.mInfo.getExtras().putLong(MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY, r3);
    }

    public boolean isImportantForAccessibility() {
        return this.mInfo.isImportantForAccessibility();
    }

    public void setImportantForAccessibility(boolean r1) {
        this.mInfo.setImportantForAccessibility(r1);
    }

    public boolean isAccessibilityDataSensitive() {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.isAccessibilityDataSensitive(this.mInfo);
    L7:
        return getBooleanProperty(64);
    }

    public void setAccessibilityDataSensitive(boolean r3) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.setAccessibilityDataSensitive(this.mInfo, r3);
        return;
    L6:
        setBooleanProperty(64, r3);
    }

    public CharSequence getPackageName() {
        return this.mInfo.getPackageName();
    }

    public void setPackageName(CharSequence r1) {
        this.mInfo.setPackageName(r1);
    }

    public CharSequence getClassName() {
        return this.mInfo.getClassName();
    }

    public void setClassName(CharSequence r1) {
        this.mInfo.setClassName(r1);
    }

    public CharSequence getText() {
        if (hasSpans() == false) goto L10;
        List<Integer> r0 = extrasIntList(SPANS_START_KEY);
        List<Integer> r1 = extrasIntList(SPANS_END_KEY);
        List<Integer> r2 = extrasIntList(SPANS_FLAGS_KEY);
        List<Integer> r3 = extrasIntList(SPANS_ID_KEY);
        int r7 = 0;
        SpannableString r4 = new SpannableString(TextUtils.substring(this.mInfo.getText(), 0, this.mInfo.getText().length()));
    L6:
        if (r7 >= r0.size()) goto L8;
        r4.setSpan(new AccessibilityClickableSpanCompat(r3.get(r7).intValue(), this, getExtras().getInt(SPANS_ACTION_ID_KEY)), r0.get(r7).intValue(), r1.get(r7).intValue(), r2.get(r7).intValue());
        r7 = r7 + 1;
        goto L6
    L8:
        return r4;
    L10:
        return this.mInfo.getText();
    }

    public void setText(CharSequence r1) {
        this.mInfo.setText(r1);
    }

    private SparseArray<WeakReference<ClickableSpan>> getOrCreateSpansFromViewTags(View r2) {
        SparseArray<WeakReference<ClickableSpan>> r1 = getSpansFromViewTags(r2);
        if (r1 != null) goto L6;
        SparseArray<WeakReference<ClickableSpan>> r3 = new SparseArray();
        r2.setTag(androidx.core.R.id.tag_accessibility_clickable_spans, r3);
        return r3;
    L6:
        return r1;
    }

    private SparseArray<WeakReference<ClickableSpan>> getSpansFromViewTags(View r1) {
        return (SparseArray) r1.getTag(androidx.core.R.id.tag_accessibility_clickable_spans);
    }

    public static ClickableSpan[] getClickableSpans(CharSequence r3) {
        if ((r3 instanceof Spanned) == true) goto L5;
        return null;
    L5:
        return (ClickableSpan[]) ((Spanned) r3).getSpans(0, r3.length(), ClickableSpan.class);
    }

    private int idForClickableSpan(ClickableSpan r2, SparseArray<WeakReference<ClickableSpan>> r3) {
        if (r3 == null) goto L11;
        int r1 = 0;
    L5:
        if (r1 >= r3.size()) goto L11;
        if (r2.equals(r3.valueAt(r1).get()) == true) goto L9;
        r1 = r1 + 1;
        goto L5
    L9:
        return r3.keyAt(r1);
    L11:
        int r4 = sClickableSpanId;
        sClickableSpanId = r4 + 1;
        return r4;
    }

    private boolean hasSpans() {
        return !extrasIntList(SPANS_START_KEY).isEmpty();
    }

    private void clearExtrasSpans() {
        this.mInfo.getExtras().remove(SPANS_START_KEY);
        this.mInfo.getExtras().remove(SPANS_END_KEY);
        this.mInfo.getExtras().remove(SPANS_FLAGS_KEY);
        this.mInfo.getExtras().remove(SPANS_ID_KEY);
    }

    private void addSpanLocationToExtras(ClickableSpan r3, Spanned r4, int r5) {
        extrasIntList(SPANS_START_KEY).add(Integer.valueOf(r4.getSpanStart(r3)));
        extrasIntList(SPANS_END_KEY).add(Integer.valueOf(r4.getSpanEnd(r3)));
        extrasIntList(SPANS_FLAGS_KEY).add(Integer.valueOf(r4.getSpanFlags(r3)));
        extrasIntList(SPANS_ID_KEY).add(Integer.valueOf(r5));
    }

    private void removeCollectedSpans(View r4) {
        SparseArray<WeakReference<ClickableSpan>> r3 = getSpansFromViewTags(r4);
        if (r3 == null) goto L14;
        ArrayList r5 = new ArrayList();
        int r0 = 0;
        int r1 = 0;
    L6:
        if (r1 >= r3.size()) goto L12;
        if (r3.valueAt(r1).get() != null) goto L10;
        r5.add(Integer.valueOf(r1));
    L10:
        r1 = r1 + 1;
    L12:
        if (r0 >= r5.size()) goto L19;
        r3.remove(((Integer) r5.get(r0)).intValue());
        r0 = r0 + 1;
        goto L12
    L19:
        return;
    }

    public CharSequence getContentDescription() {
        return this.mInfo.getContentDescription();
    }

    public CharSequence getStateDescription() {
        return Api30Impl.getStateDescription(this.mInfo);
    }

    public void setContentDescription(CharSequence r1) {
        this.mInfo.setContentDescription(r1);
    }

    public void setStateDescription(CharSequence r1) {
        Api30Impl.setStateDescription(this.mInfo, r1);
    }

    public String getUniqueId() {
        if (Build.VERSION.SDK_INT < 33) goto L7;
        return Api33Impl.getUniqueId(this.mInfo);
    L7:
        return this.mInfo.getExtras().getString(UNIQUE_ID_KEY);
    }

    public void setUniqueId(String r3) {
        if (Build.VERSION.SDK_INT < 33) goto L6;
        Api33Impl.setUniqueId(this.mInfo, r3);
        return;
    L6:
        this.mInfo.getExtras().putString(UNIQUE_ID_KEY, r3);
    }

    public void setContainerTitle(CharSequence r3) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.setContainerTitle(this.mInfo, r3);
        return;
    L6:
        this.mInfo.getExtras().putCharSequence(CONTAINER_TITLE_KEY, r3);
    }

    public CharSequence getContainerTitle() {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.getContainerTitle(this.mInfo);
    L7:
        return this.mInfo.getExtras().getCharSequence(CONTAINER_TITLE_KEY);
    }

    public void setViewIdResourceName(String r1) {
        this.mInfo.setViewIdResourceName(r1);
    }

    public String getViewIdResourceName() {
        return this.mInfo.getViewIdResourceName();
    }

    public int getLiveRegion() {
        return this.mInfo.getLiveRegion();
    }

    public void setLiveRegion(int r1) {
        this.mInfo.setLiveRegion(r1);
    }

    public int getDrawingOrder() {
        return this.mInfo.getDrawingOrder();
    }

    public void setDrawingOrder(int r1) {
        this.mInfo.setDrawingOrder(r1);
    }

    public CollectionInfoCompat getCollectionInfo() {
        AccessibilityNodeInfo.CollectionInfo r1 = this.mInfo.getCollectionInfo();
        if (r1 != null) goto L5;
        return null;
    L5:
        return new CollectionInfoCompat(r1);
    }

    public void setCollectionInfo(Object r1) {
        AccessibilityNodeInfo r0 = this.mInfo;
        if (r1 != null) goto L5;
        AccessibilityNodeInfo.CollectionInfo r2 = null;
    L6:
        r0.setCollectionInfo(r2);
        return;
    L5:
        r2 = (AccessibilityNodeInfo.CollectionInfo) ((CollectionInfoCompat) r1).mInfo;
        goto L6
    }

    public void setCollectionItemInfo(Object r1) {
        AccessibilityNodeInfo r0 = this.mInfo;
        if (r1 != null) goto L5;
        AccessibilityNodeInfo.CollectionItemInfo r2 = null;
    L6:
        r0.setCollectionItemInfo(r2);
        return;
    L5:
        r2 = (AccessibilityNodeInfo.CollectionItemInfo) ((CollectionItemInfoCompat) r1).mInfo;
        goto L6
    }

    public CollectionItemInfoCompat getCollectionItemInfo() {
        AccessibilityNodeInfo.CollectionItemInfo r1 = this.mInfo.getCollectionItemInfo();
        if (r1 != null) goto L5;
        return null;
    L5:
        return new CollectionItemInfoCompat(r1);
    }

    public RangeInfoCompat getRangeInfo() {
        AccessibilityNodeInfo.RangeInfo r1 = this.mInfo.getRangeInfo();
        if (r1 != null) goto L5;
        return null;
    L5:
        return new RangeInfoCompat(r1);
    }

    public void setRangeInfo(RangeInfoCompat r1) {
        this.mInfo.setRangeInfo((AccessibilityNodeInfo.RangeInfo) r1.mInfo);
    }

    public AccessibilityNodeInfo.ExtraRenderingInfo getExtraRenderingInfo() {
        if (Build.VERSION.SDK_INT >= 33) goto L5;
        return null;
    L5:
        return Api33Impl.getExtraRenderingInfo(this.mInfo);
    }

    public List<AccessibilityActionCompat> getActionList() {
        List<AccessibilityNodeInfo.AccessibilityAction> r5 = this.mInfo.getActionList();
        ArrayList r0 = new ArrayList();
        int r1 = r5.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.add(new AccessibilityActionCompat(r5.get(r2)));
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    public void setContentInvalid(boolean r1) {
        this.mInfo.setContentInvalid(r1);
    }

    public boolean isContentInvalid() {
        return this.mInfo.isContentInvalid();
    }

    public boolean isContextClickable() {
        return this.mInfo.isContextClickable();
    }

    public void setContextClickable(boolean r1) {
        this.mInfo.setContextClickable(r1);
    }

    public CharSequence getHintText() {
        return this.mInfo.getHintText();
    }

    public void setHintText(CharSequence r1) {
        this.mInfo.setHintText(r1);
    }

    public void setError(CharSequence r1) {
        this.mInfo.setError(r1);
    }

    public CharSequence getError() {
        return this.mInfo.getError();
    }

    public void setLabelFor(View r1) {
        this.mInfo.setLabelFor(r1);
    }

    public void setLabelFor(View r1, int r2) {
        this.mInfo.setLabelFor(r1, r2);
    }

    public AccessibilityNodeInfoCompat getLabelFor() {
        return wrapNonNullInstance(this.mInfo.getLabelFor());
    }

    public void addLabeledBy(View r2) {
        addLabeledBy(r2, -1);
    }

    public void addLabeledBy(View r3, int r4) {
        if (Build.VERSION.SDK_INT < 36) goto L6;
        Api36Impl.access$200(this.mInfo, r3, r4);
        return;
    L6:
        setLabeledBy(r3, r4);
    }

    public List<AccessibilityNodeInfoCompat> getLabeledByList() {
        if (Build.VERSION.SDK_INT >= 36) goto L5;
        ArrayList r0 = new ArrayList(1);
        AccessibilityNodeInfoCompat r2 = getLabeledBy();
        if (r2 == null) goto L9;
        r0.add(r2);
    L9:
        return r0;
    L5:
        return Api36Impl.access$300(this.mInfo);
    }

    public boolean removeLabeledBy(View r2) {
        return removeLabeledBy(r2, -1);
    }

    public boolean removeLabeledBy(View r3, int r4) {
        if (Build.VERSION.SDK_INT >= 36) goto L5;
        return false;
    L5:
        return Api36Impl.access$400(this.mInfo, r3, r4);
    }

    @Deprecated
    public void setLabeledBy(View r1) {
        this.mInfo.setLabeledBy(r1);
    }

    @Deprecated
    public void setLabeledBy(View r1, int r2) {
        this.mInfo.setLabeledBy(r1, r2);
    }

    @Deprecated
    public AccessibilityNodeInfoCompat getLabeledBy() {
        return wrapNonNullInstance(this.mInfo.getLabeledBy());
    }

    public boolean canOpenPopup() {
        return this.mInfo.canOpenPopup();
    }

    public void setCanOpenPopup(boolean r1) {
        this.mInfo.setCanOpenPopup(r1);
    }

    public List<AccessibilityNodeInfoCompat> findAccessibilityNodeInfosByViewId(String r2) {
        List<AccessibilityNodeInfo> r1 = this.mInfo.findAccessibilityNodeInfosByViewId(r2);
        ArrayList r3 = new ArrayList();
        Iterator<AccessibilityNodeInfo> r4 = r1.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.add(wrap(r4.next()));
        goto L4
    L6:
        return r3;
    }

    public Bundle getExtras() {
        return this.mInfo.getExtras();
    }

    public int getInputType() {
        return this.mInfo.getInputType();
    }

    public void setInputType(int r1) {
        this.mInfo.setInputType(r1);
    }

    public List<String> getAvailableExtraData() {
        return this.mInfo.getAvailableExtraData();
    }

    public void setAvailableExtraData(List<String> r1) {
        this.mInfo.setAvailableExtraData(r1);
    }

    public void setMaxTextLength(int r1) {
        this.mInfo.setMaxTextLength(r1);
    }

    public int getMaxTextLength() {
        return this.mInfo.getMaxTextLength();
    }

    public void setTextSelection(int r1, int r2) {
        this.mInfo.setTextSelection(r1, r2);
    }

    public int getTextSelectionStart() {
        return this.mInfo.getTextSelectionStart();
    }

    public int getTextSelectionEnd() {
        return this.mInfo.getTextSelectionEnd();
    }

    public AccessibilityNodeInfoCompat getTraversalBefore() {
        return wrapNonNullInstance(this.mInfo.getTraversalBefore());
    }

    public void setTraversalBefore(View r1) {
        this.mInfo.setTraversalBefore(r1);
    }

    public void setTraversalBefore(View r1, int r2) {
        this.mInfo.setTraversalBefore(r1, r2);
    }

    public AccessibilityNodeInfoCompat getTraversalAfter() {
        return wrapNonNullInstance(this.mInfo.getTraversalAfter());
    }

    public void setTraversalAfter(View r1) {
        this.mInfo.setTraversalAfter(r1);
    }

    public void setTraversalAfter(View r1, int r2) {
        this.mInfo.setTraversalAfter(r1, r2);
    }

    public AccessibilityWindowInfoCompat getWindow() {
        return AccessibilityWindowInfoCompat.wrapNonNullInstance(this.mInfo.getWindow());
    }

    public boolean isDismissable() {
        return this.mInfo.isDismissable();
    }

    public void setDismissable(boolean r1) {
        this.mInfo.setDismissable(r1);
    }

    public boolean isEditable() {
        return this.mInfo.isEditable();
    }

    public void setEditable(boolean r1) {
        this.mInfo.setEditable(r1);
    }

    public boolean isMultiLine() {
        return this.mInfo.isMultiLine();
    }

    public void setMultiLine(boolean r1) {
        this.mInfo.setMultiLine(r1);
    }

    public CharSequence getTooltipText() {
        return this.mInfo.getTooltipText();
    }

    public void setTooltipText(CharSequence r1) {
        this.mInfo.setTooltipText(r1);
    }

    public void setPaneTitle(CharSequence r1) {
        this.mInfo.setPaneTitle(r1);
    }

    public CharSequence getPaneTitle() {
        return this.mInfo.getPaneTitle();
    }

    public boolean isScreenReaderFocusable() {
        return this.mInfo.isScreenReaderFocusable();
    }

    public void setScreenReaderFocusable(boolean r1) {
        this.mInfo.setScreenReaderFocusable(r1);
    }

    public boolean isShowingHintText() {
        return this.mInfo.isShowingHintText();
    }

    public void setShowingHintText(boolean r1) {
        this.mInfo.setShowingHintText(r1);
    }

    public boolean isHeading() {
        return this.mInfo.isHeading();
    }

    public void setHeading(boolean r1) {
        this.mInfo.setHeading(r1);
    }

    public boolean isTextEntryKey() {
        return this.mInfo.isTextEntryKey();
    }

    public void setTextEntryKey(boolean r1) {
        this.mInfo.setTextEntryKey(r1);
    }

    public boolean hasRequestInitialAccessibilityFocus() {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return Api34Impl.hasRequestInitialAccessibilityFocus(this.mInfo);
    L7:
        return getBooleanProperty(32);
    }

    public void setRequestInitialAccessibilityFocus(boolean r3) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.setRequestInitialAccessibilityFocus(this.mInfo, r3);
        return;
    L6:
        setBooleanProperty(32, r3);
    }

    public boolean refresh() {
        return this.mInfo.refresh();
    }

    public CharSequence getRoleDescription() {
        return this.mInfo.getExtras().getCharSequence(ROLE_DESCRIPTION_KEY);
    }

    public void setRoleDescription(CharSequence r2) {
        this.mInfo.getExtras().putCharSequence(ROLE_DESCRIPTION_KEY, r2);
    }

    public TouchDelegateInfoCompat getTouchDelegateInfo() {
        AccessibilityNodeInfo.TouchDelegateInfo r1 = this.mInfo.getTouchDelegateInfo();
        if (r1 != null) goto L5;
        return null;
    L5:
        return new TouchDelegateInfoCompat(r1);
    }

    public void setTouchDelegateInfo(TouchDelegateInfoCompat r1) {
        this.mInfo.setTouchDelegateInfo(r1.mInfo);
    }

    public void setQueryFromAppProcessEnabled(View r3, boolean r4) {
        if (Build.VERSION.SDK_INT < 34) goto L6;
        Api34Impl.setQueryFromAppProcessEnabled(this.mInfo, r3, r4);
        return;
    }

    public CharSequence getSupplementalDescription() {
        if (Build.VERSION.SDK_INT < 36) goto L7;
        return Api36Impl.getSupplementalDescription(this.mInfo);
    L7:
        return this.mInfo.getExtras().getCharSequence(SUPPLEMENTAL_DESCRIPTION_KEY);
    }

    public void setSupplementalDescription(CharSequence r3) {
        if (Build.VERSION.SDK_INT < 36) goto L6;
        Api36Impl.setSupplementalDescription(this.mInfo, r3);
        return;
    L6:
        this.mInfo.getExtras().putCharSequence(SUPPLEMENTAL_DESCRIPTION_KEY, r3);
    }

    public int hashCode() {
        AccessibilityNodeInfo r0 = this.mInfo;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if ((r5 instanceof AccessibilityNodeInfoCompat) == true) goto L11;
        return false;
    L11:
        AccessibilityNodeInfoCompat r6 = (AccessibilityNodeInfoCompat) r5;
        AccessibilityNodeInfo r2 = this.mInfo;
        if (r2 != null) goto L17;
        if (r6.mInfo == null) goto L20;
        return false;
    L20:
        if (this.mVirtualDescendantId == r6.mVirtualDescendantId) goto L23;
        return false;
    L23:
        if (this.mParentVirtualDescendantId == r6.mParentVirtualDescendantId) goto L25;
        return false;
    L25:
        return true;
    L17:
        if (r2.equals(r6.mInfo) == true) goto L20;
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(super.toString());
        Rect r1 = new Rect();
        getBoundsInParent(r1);
        r0.append("; boundsInParent: " + r1);
        getBoundsInScreen(r1);
        r0.append("; boundsInScreen: " + r1);
        getBoundsInWindow(r1);
        r0.append("; boundsInWindow: " + r1);
        r0.append("; packageName: ").append(getPackageName());
        r0.append("; className: ").append(getClassName());
        r0.append("; text: ").append(getText());
        r0.append("; error: ").append(getError());
        r0.append("; maxTextLength: ").append(getMaxTextLength());
        r0.append("; stateDescription: ").append(getStateDescription());
        r0.append("; contentDescription: ").append(getContentDescription());
        r0.append("; supplementalDescription: ").append(getSupplementalDescription());
        r0.append("; tooltipText: ").append(getTooltipText());
        r0.append("; viewIdResName: ").append(getViewIdResourceName());
        r0.append("; uniqueId: ").append(getUniqueId());
        r0.append("; checkable: ").append(isCheckable());
        r0.append("; checked: ").append(getCheckedString());
        r0.append("; fieldRequired: ").append(isFieldRequired());
        r0.append("; focusable: ").append(isFocusable());
        r0.append("; focused: ").append(isFocused());
        r0.append("; selected: ").append(isSelected());
        r0.append("; clickable: ").append(isClickable());
        r0.append("; longClickable: ").append(isLongClickable());
        r0.append("; contextClickable: ").append(isContextClickable());
        r0.append("; expandedState: ").append(getExpandedStateSymbolicName(getExpandedState()));
        r0.append("; enabled: ").append(isEnabled());
        r0.append("; password: ").append(isPassword());
        r0.append("; scrollable: " + isScrollable());
        r0.append("; containerTitle: ").append(getContainerTitle());
        r0.append("; granularScrollingSupported: ").append(isGranularScrollingSupported());
        r0.append("; importantForAccessibility: ").append(isImportantForAccessibility());
        r0.append("; visible: ").append(isVisibleToUser());
        r0.append("; isTextSelectable: ").append(isTextSelectable());
        r0.append("; accessibilityDataSensitive: ").append(isAccessibilityDataSensitive());
        r0.append("; [");
        List<AccessibilityActionCompat> r5 = getActionList();
        int r2 = 0;
    L4:
        if (r2 >= r5.size()) goto L14;
        AccessibilityActionCompat r3 = r5.get(r2);
        String r4 = getActionSymbolicName(r3.getId());
        if (r4.equals("ACTION_UNKNOWN") == true) goto L8;
    L10:
        r0.append(r4);
        if (r2 == (r5.size() - 1)) goto L13;
        r0.append(", ");
    L13:
        r2 = r2 + 1;
        goto L4
    L8:
        if (r3.getLabel() == null) goto L10;
        r4 = r3.getLabel().toString();
        goto L10
    L14:
        r0.append("]");
        return r0.toString();
    }

    private void setBooleanProperty(int r5, boolean r6) {
        Bundle r4 = getExtras();
        if (r4 == null) goto L10;
        int r2 = r4.getInt(BOOLEAN_PROPERTY_KEY, 0) & (~r5);
        if (r6 == true) goto L8;
        r5 = 0;
    L8:
        r4.putInt(BOOLEAN_PROPERTY_KEY, r5 | r2);
        return;
    }

    private boolean getBooleanProperty(int r3) {
        Bundle r2 = getExtras();
        if (r2 != null) goto L6;
        return false;
    L6:
        if ((r2.getInt(BOOLEAN_PROPERTY_KEY, 0) & r3) != r3) goto L9;
        return true;
    L9:
        return false;
    }

    private String getCheckedString() {
        int r1 = getChecked();
        if (r1 != 1) goto L7;
        return "TRUE";
    L7:
        if (r1 != 2) goto L10;
        return "PARTIAL";
    L10:
        return "FALSE";
    }

    static String getActionSymbolicName(int r1) {
        if (r1 != 1) goto L5;
        return "ACTION_FOCUS";
    L5:
        if (r1 == 2) goto L92;
        switch(r1) {
            case 4: goto L90;
            case 8: goto L88;
            case 16: goto L86;
            case 32: goto L84;
            case 64: goto L82;
            case 128: goto L80;
            case 256: goto L78;
            case 512: goto L76;
            case 1024: goto L74;
            case 2048: goto L72;
            case 4096: goto L70;
            case 8192: goto L68;
            case 16384: goto L66;
            case 32768: goto L64;
            case 65536: goto L62;
            case 131072: goto L60;
            case 262144: goto L58;
            case 524288: goto L56;
            case 2097152: goto L54;
            case 16908354: goto L52;
            case 16908382: goto L50;
            default: goto L7;
        };
    L7:
        switch(r1) {
            case 16908342: goto L48;
            case 16908343: goto L46;
            case 16908344: goto L44;
            case 16908345: goto L42;
            case 16908346: goto L40;
            case 16908347: goto L38;
            case 16908348: goto L36;
            case 16908349: goto L34;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 16908356: goto L32;
            case 16908357: goto L30;
            case 16908358: goto L28;
            case 16908359: goto L26;
            case 16908360: goto L24;
            case 16908361: goto L22;
            case 16908362: goto L20;
            default: goto L9;
        };
    L9:
        switch(r1) {
            case 16908372: goto L18;
            case 16908373: goto L16;
            case 16908374: goto L14;
            case 16908375: goto L12;
            default: goto L10;
        };
    L10:
        return "ACTION_UNKNOWN";
    L12:
        return "ACTION_DRAG_CANCEL";
    L14:
        return "ACTION_DRAG_DROP";
    L16:
        return "ACTION_DRAG_START";
    L18:
        return "ACTION_IME_ENTER";
    L20:
        return "ACTION_PRESS_AND_HOLD";
    L22:
        return "ACTION_PAGE_RIGHT";
    L24:
        return "ACTION_PAGE_LEFT";
    L26:
        return "ACTION_PAGE_DOWN";
    L28:
        return "ACTION_PAGE_UP";
    L30:
        return "ACTION_HIDE_TOOLTIP";
    L32:
        return "ACTION_SHOW_TOOLTIP";
    L34:
        return "ACTION_SET_PROGRESS";
    L36:
        return "ACTION_CONTEXT_CLICK";
    L38:
        return "ACTION_SCROLL_RIGHT";
    L40:
        return "ACTION_SCROLL_DOWN";
    L42:
        return "ACTION_SCROLL_LEFT";
    L44:
        return "ACTION_SCROLL_UP";
    L46:
        return "ACTION_SCROLL_TO_POSITION";
    L48:
        return "ACTION_SHOW_ON_SCREEN";
    L50:
        return "ACTION_SCROLL_IN_DIRECTION";
    L52:
        return "ACTION_MOVE_WINDOW";
    L54:
        return "ACTION_SET_TEXT";
    L56:
        return "ACTION_COLLAPSE";
    L58:
        return "ACTION_EXPAND";
    L60:
        return "ACTION_SET_SELECTION";
    L62:
        return "ACTION_CUT";
    L64:
        return "ACTION_PASTE";
    L66:
        return "ACTION_COPY";
    L68:
        return "ACTION_SCROLL_BACKWARD";
    L70:
        return "ACTION_SCROLL_FORWARD";
    L72:
        return "ACTION_PREVIOUS_HTML_ELEMENT";
    L74:
        return "ACTION_NEXT_HTML_ELEMENT";
    L76:
        return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
    L78:
        return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
    L80:
        return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
    L82:
        return "ACTION_ACCESSIBILITY_FOCUS";
    L84:
        return "ACTION_LONG_CLICK";
    L86:
        return "ACTION_CLICK";
    L88:
        return "ACTION_CLEAR_SELECTION";
    L90:
        return "ACTION_SELECT";
    L92:
        return "ACTION_CLEAR_FOCUS";
    }

    static String getExpandedStateSymbolicName(int r1) {
        if (r1 != 0) goto L4;
        return "UNDEFINED";
    L4:
        if (r1 != 1) goto L6;
        return "COLLAPSED";
    L6:
        if (r1 != 2) goto L8;
        return "PARTIAL";
    L8:
        if (r1 == 3) goto L11;
        return "UNKNOWN";
    L11:
        return "FULL";
    }
}
