package com.disney.wdpro.facility.flex;

import android.content.Context;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.flex.BackgroundColors;
import com.disney.wdpro.support.flex.ColorFlex;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.flex.ErrorScreen;
import com.disney.wdpro.support.flex.Icon;
import h80.l;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.util.l, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a9\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b*\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001f\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0001\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 \u001a'\u0010$\u001a\u0004\u0018\u00010#*\u0004\u0018\u00010!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0003\u0010\"\u001a\u00020\u001d¢\u0006\u0004\b$\u0010%\u001a9\u0010+\u001a\u0004\u0018\u00010**\u0004\u0018\u00010&2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010-\u001a\u00020#*\u0004\u0018\u00010#¢\u0006\u0004\b-\u0010.\u001a\u0015\u00100\u001a\u0004\u0018\u00010/*\u0004\u0018\u00010\b¢\u0006\u0004\b0\u00101\u001a\u0013\u00102\u001a\u00020/*\u0004\u0018\u00010/¢\u0006\u0004\b2\u00103\u001a\u0015\u00106\u001a\u0004\u0018\u000105*\u0004\u0018\u000104¢\u0006\u0004\b6\u00107\u001a\u0013\u00109\u001a\u000208*\u0004\u0018\u00010\b¢\u0006\u0004\b9\u0010:\u001a9\u0010=\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b\"\u0004\b\u0000\u0010;\"\u0004\b\u0001\u0010<*\u0012\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000b¢\u0006\u0004\b=\u0010>\"\u0014\u0010?\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010@\"\u0014\u0010A\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010@\"\u0014\u0010B\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010@\"\u0014\u0010C\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010@\"\u0014\u0010D\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010@\"\u0014\u0010E\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010@¨\u0006F"}, d2 = {"Lcom/disney/wdpro/facility/flex/BackgroundDTO;", "Lcom/disney/wdpro/support/flex/BackgroundColors;", "f", "(Lcom/disney/wdpro/facility/flex/BackgroundDTO;)Lcom/disney/wdpro/support/flex/BackgroundColors;", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "Lcom/disney/wdpro/facility/flex/DynamicAnalytics;", "e", "(Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;)Lcom/disney/wdpro/facility/flex/DynamicAnalytics;", "", "sList1", "customAction", "", "o", "(Lcom/disney/wdpro/facility/flex/DynamicAnalytics;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/facility/flex/ErrorScreenDTO;", "Lcom/disney/wdpro/support/flex/ErrorScreen;", "k", "(Lcom/disney/wdpro/facility/flex/ErrorScreenDTO;)Lcom/disney/wdpro/support/flex/ErrorScreen;", "Lcom/disney/wdpro/facility/flex/TextDTO;", "defaultTextColorHex", "Lcom/disney/wdpro/support/dashboard/Text;", "r", "(Lcom/disney/wdpro/facility/flex/TextDTO;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/Text;", "Lcom/disney/wdpro/facility/flex/ColorsDTO;", "Lcom/disney/wdpro/support/flex/ColorFlex;", "i", "(Lcom/disney/wdpro/facility/flex/ColorsDTO;)Lcom/disney/wdpro/support/flex/ColorFlex;", "Landroid/content/Context;", "context", "", "defaultIcon", "q", "(Ljava/lang/String;Landroid/content/Context;I)Ljava/lang/String;", "Lcom/disney/wdpro/facility/flex/ImageDTO;", "defaultPeptasiaIconResId", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "m", "(Lcom/disney/wdpro/facility/flex/ImageDTO;Landroid/content/Context;I)Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Lcom/disney/wdpro/facility/flex/CtaDTO;", "analytics", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "Lcom/disney/wdpro/support/dashboard/CTA;", "g", "(Lcom/disney/wdpro/facility/flex/CtaDTO;Ljava/util/Map;Lcom/disney/wdpro/support/dashboard/Action;)Lcom/disney/wdpro/support/dashboard/CTA;", "a", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Lcom/disney/wdpro/support/flex/ColorUI;", "j", "(Ljava/lang/String;)Lcom/disney/wdpro/support/flex/ColorUI;", "b", "(Lcom/disney/wdpro/support/flex/ColorUI;)Lcom/disney/wdpro/support/flex/ColorUI;", "Lcom/disney/wdpro/facility/flex/IconDTO;", "Lcom/disney/wdpro/support/flex/Icon;", "l", "(Lcom/disney/wdpro/facility/flex/IconDTO;)Lcom/disney/wdpro/support/flex/Icon;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "d", "(Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "K", "V", "c", "(Ljava/util/Map;)Ljava/util/Map;", "BLACK_COLOR_STRING", "Ljava/lang/String;", "DEFAULT_CTA_COLOR", "TRANSPARENT", "DEFAULT_CTA_COLOR_WHITE", "DEFAULT_CTA_COLOR_ACTIVE", "DEFAULT_CTA_COLOR_DISABLED", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlexExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexExt.kt\ncom/disney/wdpro/support/util/FlexExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
public final class BackgroundDTO {

    @NotNull
    public static final String BLACK_COLOR_STRING = "000000";

    @NotNull
    public static final String DEFAULT_CTA_COLOR = "0079BC";

    @NotNull
    public static final String DEFAULT_CTA_COLOR_ACTIVE = "083C5D";

    @NotNull
    public static final String DEFAULT_CTA_COLOR_DISABLED = "B7E4F7";

    @NotNull
    public static final String DEFAULT_CTA_COLOR_WHITE = "FFFFFF";

    @NotNull
    public static final String TRANSPARENT = "00000000";

    @NotNull
    public static final ImageDefinition a(@Nullable ImageDefinition imageDefinition) {
        return imageDefinition == null ? new ImageDefinition(null, null, null, null, null, null, null, null, null, 0, null, null, 4095, null) : imageDefinition;
    }

    @NotNull
    public static final ColorUI b(@Nullable ColorUI colorUI) {
        return colorUI == null ? new ColorUI(null, 1, null) : colorUI;
    }

    @NotNull
    public static final <K, V> Map<K, V> c(@NotNull Map<? extends K, ? extends V> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            V value = entry.getValue();
            if (value != null) {
                linkedHashMap.put(entry.getKey(), value);
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public static final Action.DeepLink d(@Nullable String str) {
        if (str == null) {
            str = "";
        }
        return new Action.DeepLink(str, null, null, 6, null);
    }

    @Nullable
    public static final DynamicAnalytics e(@Nullable DynamicAnalyticsDTO dynamicAnalyticsDTO) {
        String str;
        String str2;
        if (dynamicAnalyticsDTO == null) {
            return null;
        }
        String action = dynamicAnalyticsDTO.getAction();
        if (action == null) {
            action = "";
        }
        String impressionAction = dynamicAnalyticsDTO.getImpressionAction();
        if (impressionAction == null) {
            impressionAction = "";
        }
        Map data = dynamicAnalyticsDTO.getData();
        if (data == null) {
            data = MapsKt.emptyMap();
        }
        Map mapC = c(data);
        String swipeAction = dynamicAnalyticsDTO.getSwipeAction();
        if (swipeAction == null) {
            swipeAction = "";
        }
        String state = dynamicAnalyticsDTO.getState();
        if (state == null) {
            String str3 = swipeAction;
            str2 = "";
            str = str3;
        } else {
            str = swipeAction;
            str2 = state;
        }
        return new DynamicAnalytics(action, impressionAction, mapC, str, str2);
    }

    @Nullable
    public static final BackgroundColors f(@Nullable com.disney.wdpro.facility.flex.BackgroundDTO backgroundDTO) {
        if (backgroundDTO == null) {
            return null;
        }
        ColorUI colorUIB = b(j(backgroundDTO.getGroutColor()));
        ColorUI colorUIB2 = b(j(backgroundDTO.getShadowColor()));
        ColorUI colorUIB3 = b(j(backgroundDTO.getStatusBarColor()));
        String statusBarTextStyle = backgroundDTO.getStatusBarTextStyle();
        if (statusBarTextStyle == null) {
            statusBarTextStyle = "";
        }
        return new BackgroundColors(colorUIB, colorUIB2, colorUIB3, statusBarTextStyle);
    }

    @Nullable
    public static final CTA g(@Nullable CtaDTO ctaDTO, @Nullable Map<String, String> map, @Nullable Action action) {
        String deepLink;
        String strColor$default;
        ColorUI borderColor;
        String strColor$default2;
        ColorUI backgroundColor;
        String strColor$default3;
        ColorUI textColor;
        String strColor$default4;
        ColorUI borderColor2;
        String strColor$default5;
        ColorUI backgroundColor2;
        String strColor$default6;
        ColorUI textColor2;
        String strColor$default7;
        ColorUI borderColor3;
        ColorUI backgroundColor3;
        String strColor$default8;
        ColorUI textColor3;
        String strColor$default9;
        if (ctaDTO == null || (((deepLink = ctaDTO.getDeepLink()) == null || StringsKt.isBlank(deepLink)) && action == null)) {
            return null;
        }
        ColorFlex colorFlexI = i(ctaDTO.getDefaultColors());
        ColorFlex colorFlexI2 = i(ctaDTO.getFilledColors());
        ColorFlex colorFlexI3 = i(ctaDTO.getDisabledColors());
        String title = ctaDTO.getTitle();
        if (title == null) {
            title = "";
        }
        Text text = new Text(title, ctaDTO.getAccessibility(), null, null, null, null, 60, null);
        Action actionD = action == null ? d(ctaDTO.getDeepLink()) : action;
        String str = (colorFlexI == null || (textColor3 = colorFlexI.getTextColor()) == null || (strColor$default9 = ColorUI.color$default(textColor3, null, 1, null)) == null) ? DEFAULT_CTA_COLOR : strColor$default9;
        String str2 = (colorFlexI == null || (backgroundColor3 = colorFlexI.getBackgroundColor()) == null || (strColor$default8 = ColorUI.color$default(backgroundColor3, null, 1, null)) == null) ? DEFAULT_CTA_COLOR : strColor$default8;
        if (colorFlexI == null || (borderColor3 = colorFlexI.getBorderColor()) == null || (strColor$default = ColorUI.color$default(borderColor3, null, 1, null)) == null) {
            strColor$default = TRANSPARENT;
        }
        String str3 = strColor$default;
        String str4 = (colorFlexI2 == null || (textColor2 = colorFlexI2.getTextColor()) == null || (strColor$default7 = ColorUI.color$default(textColor2, null, 1, null)) == null) ? DEFAULT_CTA_COLOR_WHITE : strColor$default7;
        String str5 = (colorFlexI2 == null || (backgroundColor2 = colorFlexI2.getBackgroundColor()) == null || (strColor$default6 = ColorUI.color$default(backgroundColor2, null, 1, null)) == null) ? DEFAULT_CTA_COLOR_ACTIVE : strColor$default6;
        String str6 = (colorFlexI2 == null || (borderColor2 = colorFlexI2.getBorderColor()) == null || (strColor$default5 = ColorUI.color$default(borderColor2, null, 1, null)) == null) ? DEFAULT_CTA_COLOR_ACTIVE : strColor$default5;
        String str7 = (colorFlexI3 == null || (textColor = colorFlexI3.getTextColor()) == null || (strColor$default4 = ColorUI.color$default(textColor, null, 1, null)) == null) ? DEFAULT_CTA_COLOR_DISABLED : strColor$default4;
        String str8 = (colorFlexI3 == null || (backgroundColor = colorFlexI3.getBackgroundColor()) == null || (strColor$default3 = ColorUI.color$default(backgroundColor, null, 1, null)) == null) ? DEFAULT_CTA_COLOR_WHITE : strColor$default3;
        String str9 = (colorFlexI3 == null || (borderColor = colorFlexI3.getBorderColor()) == null || (strColor$default2 = ColorUI.color$default(borderColor, null, 1, null)) == null) ? DEFAULT_CTA_COLOR_DISABLED : strColor$default2;
        Boolean boolIsEnabled = ctaDTO.isEnabled();
        return new CTA(text, actionD, map, null, null, boolIsEnabled != null ? boolIsEnabled.booleanValue() : true, str, str2, str3, str4, str5, str6, str7, str8, str9, null, null, 98328, null);
    }

    public static /* synthetic */ CTA h(CtaDTO ctaDTO, Map map, Action action, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            action = null;
        }
        return g(ctaDTO, map, action);
    }

    @Nullable
    public static final ColorFlex i(@Nullable ColorsDTO colorsDTO) {
        if (colorsDTO != null) {
            return new ColorFlex(b(j(colorsDTO.getBackgroundColor())), b(j(colorsDTO.getBorderColor())), b(j(colorsDTO.getTextColor())));
        }
        return null;
    }

    @Nullable
    public static final ColorUI j(@Nullable String str) {
        if (str != null) {
            return new ColorUI(str);
        }
        return null;
    }

    @Nullable
    public static final ErrorScreen k(@Nullable ErrorScreenDTO errorScreenDTO) {
        if (errorScreenDTO == null) {
            return null;
        }
        DynamicAnalytics dynamicAnalyticsE = e(errorScreenDTO.getAnalytics());
        if (dynamicAnalyticsE == null) {
            dynamicAnalyticsE = new DynamicAnalytics((String) null, (String) null, (Map) null, (String) null, (String) null, 31, (DefaultConstructorMarker) null);
        }
        ColorUI colorUIB = b(j(errorScreenDTO.getBackgroundColor()));
        Icon iconL = l(errorScreenDTO.getIcon());
        if (iconL == null) {
            iconL = new Icon(null, null, null, 7, null);
        }
        Text textS = s(errorScreenDTO.getSubtitle(), null, 1, null);
        if (textS == null) {
            textS = new Text("", null, null, null, null, null, 62, null);
        }
        Text textS2 = s(errorScreenDTO.getTitle(), null, 1, null);
        return new ErrorScreen(dynamicAnalyticsE, colorUIB, iconL, textS, textS2 == null ? new Text("", null, null, null, null, null, 62, null) : textS2);
    }

    @Nullable
    public static final Icon l(@Nullable IconDTO iconDTO) {
        if (iconDTO == null) {
            return null;
        }
        String accessibility = iconDTO.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        String hexCharacter = iconDTO.getHexCharacter();
        return new Icon(accessibility, hexCharacter != null ? hexCharacter : "", new ColorUI(iconDTO.getIconColor()));
    }

    @Nullable
    public static final ImageDefinition m(@Nullable ImageDTO imageDTO, @NotNull Context context, int i) {
        String iconColor;
        IconDTO icon;
        IconDTO icon2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (imageDTO == null) {
            return null;
        }
        ImageType imageTypeB = new w().b(imageDTO.getType());
        String src = imageDTO.getSrc();
        ItemDTO placeholder = imageDTO.getPlaceholder();
        String strQ = q((placeholder == null || (icon2 = placeholder.getIcon()) == null) ? null : icon2.getHexCharacter(), context, i);
        ItemDTO placeholder2 = imageDTO.getPlaceholder();
        if (placeholder2 == null || (iconColor = placeholder2.getIconColor()) == null) {
            ItemDTO placeholder3 = imageDTO.getPlaceholder();
            iconColor = (placeholder3 == null || (icon = placeholder3.getIcon()) == null) ? null : icon.getIconColor();
        }
        ColorUI colorUIJ = j(iconColor);
        String strColor = colorUIJ != null ? colorUIJ.color(BLACK_COLOR_STRING) : null;
        ItemDTO placeholder4 = imageDTO.getPlaceholder();
        ColorUI colorUIJ2 = j(placeholder4 != null ? placeholder4.getBackgroundColor() : null);
        return new ImageDefinition(src, imageTypeB, strQ, null, strColor, colorUIJ2 != null ? colorUIJ2.color(null) : null, null, imageDTO.getAccessibility(), null, 0, null, null, 3912, null);
    }

    public static /* synthetic */ ImageDefinition n(ImageDTO imageDTO, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = l.icon_view_gallery;
        }
        return m(imageDTO, context, i);
    }

    @Nullable
    public static final Map<String, String> o(@Nullable DynamicAnalytics dynamicAnalytics, @Nullable String str, @Nullable String str2) {
        Map<? extends String, ? extends String> data;
        if (dynamicAnalytics == null || (data = dynamicAnalytics.getData()) == null) {
            return null;
        }
        if (str2 == null) {
            str2 = dynamicAnalytics.getAction();
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("action", str2)});
        mapMutableMapOf.putAll(data);
        if (str != null) {
            mapMutableMapOf.put("s.list1", str);
        }
        return mapMutableMapOf;
    }

    public static /* synthetic */ Map p(DynamicAnalytics dynamicAnalytics, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return o(dynamicAnalytics, str, str2);
    }

    @Nullable
    public static final String q(@Nullable String str, @NotNull Context context, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(f0.v(context, str, i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (String) obj;
    }

    @Nullable
    public static final Text r(@Nullable TextDTO textDTO, @Nullable String str) {
        if (textDTO == null) {
            return null;
        }
        String textColor = textDTO.getTextColor();
        if (textColor != null) {
            str = textColor;
        }
        ColorUI colorUIJ = j(str);
        String accessibility = textDTO.getAccessibility();
        if (accessibility == null && (accessibility = textDTO.getRichText()) == null) {
            accessibility = textDTO.getText();
        }
        String str2 = accessibility;
        ColorUI colorUIJ2 = j(textDTO.getBackgroundColor());
        String richText = textDTO.getRichText();
        if (richText == null && (richText = textDTO.getText()) == null) {
            richText = "";
        }
        return new Text(richText, str2, null, colorUIJ != null ? ColorUI.color$default(colorUIJ, null, 1, null) : null, colorUIJ2, colorUIJ, 4, null);
    }

    public static /* synthetic */ Text s(TextDTO textDTO, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return r(textDTO, str);
    }
}
