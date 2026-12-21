package co.ujet.android.commons.util;

import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.google.android.material.button.MaterialButton;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AccessibilityUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001VB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\bJ\u0084\u0001\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u001f2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020(2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010+\u001a\u00020\b2\b\b\u0002\u0010,\u001a\u00020\b2\b\b\u0002\u0010-\u001a\u00020\b2\b\b\u0002\u0010.\u001a\u00020\u000f2\b\b\u0002\u0010/\u001a\u00020\u000f2\b\b\u0002\u00100\u001a\u00020\u000f2\b\b\u0002\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u000eJ\u000e\u00103\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u00104\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\bJ\u0006\u00105\u001a\u00020\u001dJ:\u00106\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00107\u001a\u0002082 \u00109\u001a\u001c\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010;\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u001d0:H\u0002J\u001e\u0010<\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020>2\u0006\u00102\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\bJ\u0016\u0010@\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\bJ\u0010\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\bH\u0002J\u0016\u0010C\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010B\u001a\u00020\bJ\u000e\u0010D\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010E\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020>2\u0006\u0010F\u001a\u00020\u001fJ¸\u0001\u0010G\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0016\b\u0002\u0010H\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000f\u0018\u00010I2\u0016\b\u0002\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000f\u0018\u00010I2\u0016\b\u0002\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000f\u0018\u00010I2\u0016\b\u0002\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000f\u0018\u00010I2\u0016\b\u0002\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000f\u0018\u00010I2\u0016\b\u0002\u0010N\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000f\u0018\u00010I2\u0016\b\u0002\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000f\u0018\u00010IJ\"\u0010P\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020\u000f2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\bJ$\u0010S\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00107\u001a\u0002082\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\bH\u0002J\u0016\u0010U\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010B\u001a\u00020\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006W"}, d2 = {"Lco/ujet/android/commons/util/AccessibilityUtil;", "", "()V", "ACCESSIBILITY_WAIT_TIMER", "", "getACCESSIBILITY_WAIT_TIMER", "()J", "BUTTON_ROLE", "", "CUSTOM_PICKER_VIEW_ACTION", "CUSTOM_PICKER_VIEW_ROLE", "IMAGE_ROLE", "announcementMap", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "ignoreNextButtonFocus", "getIgnoreNextButtonFocus", "()Z", "setIgnoreNextButtonFocus", "(Z)V", "isBackButtonClicked", "setBackButtonClicked", "isCountryCodeClicked", "setCountryCodeClicked", "isPsaActionClicked", "setPsaActionClicked", "addButtonRole", "", "view", "Landroid/view/View;", "addButtonRoleToToggleButton", "button", "Lcom/google/android/material/button/MaterialButton;", "actionText", "addChatUserRole", "userRole", "mainContainer", "message", "Landroid/widget/TextView;", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "resend", "documentType", "videoType", "imageType", "isImage", "isVideo", "isDocument", "isClickable", "adapterPosition", "addImageRole", "changeAccessibilityClickDescription", "clearAnnouncementMap", "getAccessibilityInfo", "accessibilityType", "Lco/ujet/android/commons/util/AccessibilityUtil$AccessibilityRequestType;", "callback", "Lkotlin/Function3;", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "invokeAnnouncementOnce", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "announcement", "invokeTalkbackAnnouncementEvent", "messageEndsWithPeriod", MessagingConstants.ContentCard.UIKeys.TEXT, "overrideContentDescription", "setHeading", "setupInitialFocus", "decorView", "setupKeyboardAccessibility", "onDpadDown", "Lkotlin/Function1;", "onTab", "onTabOrDpadDown", "onDpadUp", "onEnter", "onDpadRight", "onDpadLeft", "updateAccessibilityAction", "ignoreAction", "roleDescription", "updateAccessibilityInfo", "overrideText", "updateRoleDescription", "AccessibilityRequestType", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccessibilityUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityUtil.kt\nco/ujet/android/commons/util/AccessibilityUtil\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,264:1\n260#2:265\n260#2:266\n*S KotlinDebug\n*F\n+ 1 AccessibilityUtil.kt\nco/ujet/android/commons/util/AccessibilityUtil\n*L\n62#1:265\n67#1:266\n*E\n"})
public final class AccessibilityUtil {
    public static final String BUTTON_ROLE = "Button";
    public static final String CUSTOM_PICKER_VIEW_ACTION = "use two fingers to swipe up or down to adjust";
    public static final String CUSTOM_PICKER_VIEW_ROLE = "picker item adjustable";
    public static final String IMAGE_ROLE = "Image";
    private static boolean ignoreNextButtonFocus;
    private static boolean isBackButtonClicked;
    private static boolean isCountryCodeClicked;
    private static boolean isPsaActionClicked;
    public static final AccessibilityUtil INSTANCE = new AccessibilityUtil();
    private static final long ACCESSIBILITY_WAIT_TIMER = TimeUnit.MILLISECONDS.toMillis(900);
    private static final HashMap<Integer, Boolean> announcementMap = new HashMap<>();

    /* JADX INFO: compiled from: AccessibilityUtil.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lco/ujet/android/commons/util/AccessibilityUtil$AccessibilityRequestType;", "", "(Ljava/lang/String;I)V", "ADD_BUTTON_ROLE", "ADD_IMAGE_ROLE", "ADD_ACTION", "IGNORE_ACTION", "OVERRIDE_TEXT", "SET_VIEW_AS_HEADING", "CHANGE_CLICK_ACTION_LABEL", "ADD_BUTTON_ROLE_TO_TOGGLE_BUTTON", "UPDATE_ROLE_DESCRIPTION", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum AccessibilityRequestType {
        ADD_BUTTON_ROLE,
        ADD_IMAGE_ROLE,
        ADD_ACTION,
        IGNORE_ACTION,
        OVERRIDE_TEXT,
        SET_VIEW_AS_HEADING,
        CHANGE_CLICK_ACTION_LABEL,
        ADD_BUTTON_ROLE_TO_TOGGLE_BUTTON,
        UPDATE_ROLE_DESCRIPTION
    }

    private AccessibilityUtil() {
    }

    public final long getACCESSIBILITY_WAIT_TIMER() {
        return ACCESSIBILITY_WAIT_TIMER;
    }

    public final boolean isBackButtonClicked() {
        return isBackButtonClicked;
    }

    public final void setBackButtonClicked(boolean z) {
        isBackButtonClicked = z;
    }

    public final boolean getIgnoreNextButtonFocus() {
        return ignoreNextButtonFocus;
    }

    public final void setIgnoreNextButtonFocus(boolean z) {
        ignoreNextButtonFocus = z;
    }

    public final boolean isPsaActionClicked() {
        return isPsaActionClicked;
    }

    public final void setPsaActionClicked(boolean z) {
        isPsaActionClicked = z;
    }

    public final boolean isCountryCodeClicked() {
        return isCountryCodeClicked;
    }

    public final void setCountryCodeClicked(boolean z) {
        isCountryCodeClicked = z;
    }

    public final void addButtonRole(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        updateAccessibilityInfo$default(this, view, AccessibilityRequestType.ADD_BUTTON_ROLE, null, 4, null);
    }

    public final void addImageRole(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        updateAccessibilityInfo$default(this, view, AccessibilityRequestType.ADD_IMAGE_ROLE, null, 4, null);
    }

    public final void addChatUserRole(String userRole, View mainContainer, TextView message, TextView timestamp, TextView resend, String documentType, String videoType, String imageType, boolean isImage, boolean isVideo, boolean isDocument, boolean isClickable, int adapterPosition) {
        Intrinsics.checkNotNullParameter(userRole, "userRole");
        Intrinsics.checkNotNullParameter(mainContainer, "mainContainer");
        Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        mainContainer.setFocusable(true);
        if (!isClickable) {
            updateAccessibilityAction(mainContainer, true, null);
        }
        String string = "";
        CharSequence text = timestamp.getVisibility() == 0 ? timestamp.getText() : "";
        CharSequence text2 = (resend == null || resend.getVisibility() != 0) ? "" : resend.getText();
        if (isImage) {
            documentType = imageType;
        } else if (!isDocument) {
            documentType = isVideo ? videoType : "";
        }
        if (message != null) {
            if (messageEndsWithPeriod(message.getText().toString())) {
                string = message.getText().toString();
            } else {
                string = ((Object) message.getText()) + ".";
            }
        }
        if (isImage || isVideo) {
            mainContainer.setContentDescription(userRole);
            updateRoleDescription(mainContainer, documentType + " " + string + " " + ((Object) text2) + " " + ((Object) text));
        } else {
            mainContainer.setContentDescription(userRole + " " + documentType + " " + string + " " + ((Object) text2) + " " + ((Object) text));
        }
        Object systemService = mainContainer.getContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        invokeAnnouncementOnce((AccessibilityManager) systemService, adapterPosition, userRole + " " + documentType + " " + string + " " + ((Object) text2) + " " + ((Object) text));
    }

    private final boolean messageEndsWithPeriod(String text) {
        return text.length() > 0 && StringsKt.last(text) == '.';
    }

    public static /* synthetic */ void updateAccessibilityAction$default(AccessibilityUtil accessibilityUtil, View view, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = BUTTON_ROLE;
        }
        accessibilityUtil.updateAccessibilityAction(view, z, str);
    }

    public final void updateAccessibilityAction(View view, boolean ignoreAction, String roleDescription) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (ignoreAction) {
            updateAccessibilityInfo(view, AccessibilityRequestType.IGNORE_ACTION, roleDescription);
        } else {
            updateAccessibilityInfo(view, AccessibilityRequestType.ADD_ACTION, roleDescription);
        }
    }

    public final void overrideContentDescription(View view, String text) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(text, MessagingConstants.ContentCard.UIKeys.TEXT);
        updateAccessibilityInfo(view, AccessibilityRequestType.OVERRIDE_TEXT, text);
    }

    public final void setupInitialFocus(AccessibilityManager accessibilityManager, View decorView) {
        Intrinsics.checkNotNullParameter(accessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(decorView, "decorView");
        if (accessibilityManager.isEnabled()) {
            decorView.sendAccessibilityEvent(8);
        }
    }

    public final void setHeading(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        updateAccessibilityInfo$default(this, view, AccessibilityRequestType.SET_VIEW_AS_HEADING, null, 4, null);
    }

    public final void invokeTalkbackAnnouncementEvent(AccessibilityManager accessibilityManager, String announcement) {
        Intrinsics.checkNotNullParameter(accessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(announcement, "announcement");
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEvent = new AccessibilityEvent(16384);
            accessibilityEvent.getText().add(announcement);
            accessibilityManager.sendAccessibilityEvent(accessibilityEvent);
        }
    }

    static /* synthetic */ void updateAccessibilityInfo$default(AccessibilityUtil accessibilityUtil, View view, AccessibilityRequestType accessibilityRequestType, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        accessibilityUtil.updateAccessibilityInfo(view, accessibilityRequestType, str);
    }

    private final void updateAccessibilityInfo(View view, AccessibilityRequestType accessibilityType, final String overrideText) {
        getAccessibilityInfo(view, accessibilityType, new Function3<View, AccessibilityNodeInfoCompat, AccessibilityRequestType, Unit>() { // from class: co.ujet.android.commons.util.AccessibilityUtil.updateAccessibilityInfo.1

            /* JADX INFO: renamed from: co.ujet.android.commons.util.AccessibilityUtil$updateAccessibilityInfo$1$WhenMappings */
            /* JADX INFO: compiled from: AccessibilityUtil.kt */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[AccessibilityRequestType.values().length];
                    try {
                        iArr[AccessibilityRequestType.ADD_BUTTON_ROLE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[AccessibilityRequestType.ADD_IMAGE_ROLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[AccessibilityRequestType.OVERRIDE_TEXT.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[AccessibilityRequestType.IGNORE_ACTION.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[AccessibilityRequestType.ADD_ACTION.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[AccessibilityRequestType.SET_VIEW_AS_HEADING.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr[AccessibilityRequestType.CHANGE_CLICK_ACTION_LABEL.ordinal()] = 7;
                    } catch (NoSuchFieldError unused7) {
                    }
                    try {
                        iArr[AccessibilityRequestType.ADD_BUTTON_ROLE_TO_TOGGLE_BUTTON.ordinal()] = 8;
                    } catch (NoSuchFieldError unused8) {
                    }
                    try {
                        iArr[AccessibilityRequestType.UPDATE_ROLE_DESCRIPTION.ordinal()] = 9;
                    } catch (NoSuchFieldError unused9) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((View) obj, (AccessibilityNodeInfoCompat) obj2, (AccessibilityRequestType) obj3);
                return Unit.INSTANCE;
            }

            public final void invoke(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, AccessibilityRequestType accessibilityRequestType) {
                Intrinsics.checkNotNullParameter(view2, "host");
                Intrinsics.checkNotNullParameter(accessibilityRequestType, "type");
                switch (WhenMappings.$EnumSwitchMapping$0[accessibilityRequestType.ordinal()]) {
                    case 1:
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setRoleDescription(AccessibilityUtil.BUTTON_ROLE);
                            break;
                        }
                        break;
                    case 2:
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setRoleDescription(AccessibilityUtil.IMAGE_ROLE);
                            break;
                        }
                        break;
                    case 3:
                        String str = overrideText;
                        if (str != null && str.length() > 0 && accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setText(overrideText);
                            break;
                        }
                        break;
                    case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                        String str2 = overrideText;
                        if (str2 != null && str2.length() != 0 && accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setRoleDescription(AccessibilityUtil.BUTTON_ROLE);
                        }
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
                        }
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_LONG_CLICK);
                        }
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setClickable(false);
                        }
                        view2.setClickable(false);
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setLongClickable(false);
                            break;
                        }
                        break;
                    case 5:
                        String str3 = overrideText;
                        if (str3 != null && str3.length() != 0 && accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setRoleDescription(AccessibilityUtil.BUTTON_ROLE);
                        }
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
                        }
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setClickable(true);
                        }
                        view2.setClickable(true);
                        break;
                    case 6:
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setHeading(true);
                            break;
                        }
                        break;
                    case 7:
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, overrideText));
                        }
                        break;
                    case 8:
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setStateDescription(accessibilityNodeInfoCompat.getText());
                        }
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setRoleDescription(AccessibilityUtil.BUTTON_ROLE);
                        }
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, overrideText));
                        }
                        break;
                    case 9:
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setRoleDescription(overrideText);
                            break;
                        }
                        break;
                }
            }
        });
    }

    private final void getAccessibilityInfo(View view, final AccessibilityRequestType accessibilityType, final Function3<? super View, ? super AccessibilityNodeInfoCompat, ? super AccessibilityRequestType, Unit> callback) {
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: co.ujet.android.commons.util.AccessibilityUtil.getAccessibilityInfo.1
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                callback.invoke(host, info, accessibilityType);
            }
        });
    }

    public final void changeAccessibilityClickDescription(View view, String actionText) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(actionText, "actionText");
        updateAccessibilityInfo(view, AccessibilityRequestType.CHANGE_CLICK_ACTION_LABEL, actionText);
    }

    public final void addButtonRoleToToggleButton(MaterialButton button, String actionText) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(actionText, "actionText");
        updateAccessibilityInfo(button, AccessibilityRequestType.ADD_BUTTON_ROLE_TO_TOGGLE_BUTTON, actionText);
    }

    public final void invokeAnnouncementOnce(AccessibilityManager accessibilityManager, int adapterPosition, String announcement) {
        Intrinsics.checkNotNullParameter(accessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(announcement, "announcement");
        HashMap<Integer, Boolean> map = announcementMap;
        if (map.get(Integer.valueOf(adapterPosition)) == null) {
            invokeTalkbackAnnouncementEvent(accessibilityManager, announcement);
            map.put(Integer.valueOf(adapterPosition), Boolean.TRUE);
        }
    }

    public final void updateRoleDescription(View view, String text) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(text, MessagingConstants.ContentCard.UIKeys.TEXT);
        updateAccessibilityInfo(view, AccessibilityRequestType.UPDATE_ROLE_DESCRIPTION, text);
    }

    public final void clearAnnouncementMap() {
        announcementMap.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setupKeyboardAccessibility$default(AccessibilityUtil accessibilityUtil, View view, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function1 function7, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        if ((i & 4) != 0) {
            function2 = null;
        }
        if ((i & 8) != 0) {
            function3 = null;
        }
        if ((i & 16) != 0) {
            function4 = null;
        }
        if ((i & 32) != 0) {
            function5 = null;
        }
        if ((i & 64) != 0) {
            function6 = null;
        }
        if ((i & 128) != 0) {
            function7 = null;
        }
        accessibilityUtil.setupKeyboardAccessibility(view, function1, function2, function3, function4, function5, function6, function7);
    }

    public final void setupKeyboardAccessibility(View view, final Function1<? super View, Boolean> onDpadDown, final Function1<? super View, Boolean> onTab, final Function1<? super View, Boolean> onTabOrDpadDown, final Function1<? super View, Boolean> onDpadUp, final Function1<? super View, Boolean> onEnter, final Function1<? super View, Boolean> onDpadRight, final Function1<? super View, Boolean> onDpadLeft) {
        if (view != null) {
            view.setOnKeyListener(new View.OnKeyListener() { // from class: co.ujet.android.commons.util.AccessibilityUtil$$ExternalSyntheticLambda0
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    return AccessibilityUtil.setupKeyboardAccessibility$lambda$0(onTab, onTabOrDpadDown, onDpadDown, onDpadUp, onEnter, onDpadRight, onDpadLeft, view2, i, keyEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    public static final boolean setupKeyboardAccessibility$lambda$0(Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function1 function7, View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (i == 61) {
            if (function1 == null) {
                if (function2 != null) {
                    Intrinsics.checkNotNullExpressionValue(view, "v");
                    if (((Boolean) function2.invoke(view)).booleanValue()) {
                    }
                }
                return false;
            }
            Intrinsics.checkNotNullExpressionValue(view, "v");
            if (!((Boolean) function1.invoke(view)).booleanValue()) {
                if (function2 != null) {
                    Intrinsics.checkNotNullExpressionValue(view, "v");
                    if (((Boolean) function2.invoke(view)).booleanValue()) {
                    }
                }
                return false;
            }
            return true;
        }
        if (i != 66) {
            switch (i) {
                case 19:
                    if (function4 != null) {
                        Intrinsics.checkNotNullExpressionValue(view, "v");
                        if (((Boolean) function4.invoke(view)).booleanValue()) {
                            return true;
                        }
                    }
                    return false;
                case 20:
                    if (function3 == null) {
                        if (function2 != null) {
                            Intrinsics.checkNotNullExpressionValue(view, "v");
                            if (((Boolean) function2.invoke(view)).booleanValue()) {
                            }
                        }
                        return false;
                    }
                    Intrinsics.checkNotNullExpressionValue(view, "v");
                    if (!((Boolean) function3.invoke(view)).booleanValue()) {
                        if (function2 != null) {
                            Intrinsics.checkNotNullExpressionValue(view, "v");
                            if (((Boolean) function2.invoke(view)).booleanValue()) {
                            }
                        }
                        return false;
                    }
                    return true;
                case 21:
                    if (function7 != null) {
                        Intrinsics.checkNotNullExpressionValue(view, "v");
                        if (((Boolean) function7.invoke(view)).booleanValue()) {
                            return true;
                        }
                    }
                    return false;
                case 22:
                    if (function6 != null) {
                        Intrinsics.checkNotNullExpressionValue(view, "v");
                        if (((Boolean) function6.invoke(view)).booleanValue()) {
                            return true;
                        }
                    }
                    return false;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (function5 != null) {
            Intrinsics.checkNotNullExpressionValue(view, "v");
            if (((Boolean) function5.invoke(view)).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
