package com.disney.hkdluilib.view.optionpickerrevamp;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.google.android.gms.vision.barcode.Barcode;
import j70.d;
import j70.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.j;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\bL\b\u0087\b\u0018\u00002\u00020\u0001Bå\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u001b\u001a\u00020\r\u0012\b\b\u0002\u0010\u001c\u001a\u00020\r\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010!J\u0010\u0010'\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010*\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010!J\u0010\u0010-\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b,\u0010&J\u0012\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b0\u0010/J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010!J\u0012\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b2\u0010/J\u0012\u00103\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b7\u0010&J\u0010\u00108\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b8\u0010&J\u0012\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b9\u0010/J\u0012\u0010:\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b<\u0010/J\u0010\u0010=\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b=\u0010&J\u0010\u0010>\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b>\u0010&J\u0010\u0010?\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b?\u0010#Jö\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b@\u0010AJ\u0010\u0010C\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bC\u0010!J\u0010\u0010D\u001a\u00020\rHÖ\u0001¢\u0006\u0004\bD\u0010&J\u001a\u0010F\u001a\u00020\u00042\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bF\u0010GR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010H\u001a\u0004\bI\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010J\u001a\u0004\b\u0005\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010H\u001a\u0004\bK\u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010L\u001a\u0004\bM\u0010&R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010N\u001a\u0004\bO\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010H\u001a\u0004\bP\u0010!R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010L\u001a\u0004\bQ\u0010&R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010R\u001a\u0004\bS\u0010/R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010R\u001a\u0004\bT\u0010/R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010H\u001a\u0004\bU\u0010!R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0011\u0010R\u001a\u0004\bV\u0010/R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0012\u0010W\u001a\u0004\bX\u00104R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010Y\u001a\u0004\bZ\u00106R\u0017\u0010\u0015\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0015\u0010L\u001a\u0004\b[\u0010&R\u0017\u0010\u0016\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0016\u0010L\u001a\u0004\b\\\u0010&R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0017\u0010R\u001a\u0004\b]\u0010/R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010^\u001a\u0004\b_\u0010;R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001a\u0010R\u001a\u0004\b`\u0010/R\u0017\u0010\u001b\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001b\u0010L\u001a\u0004\ba\u0010&R\u0017\u0010\u001c\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001c\u0010L\u001a\u0004\bb\u0010&R\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010J\u001a\u0004\bc\u0010#¨\u0006d"}, d2 = {"Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemDisplayModel;", "", "", NotificationCenterActivity.NOTIFICATION_ID, "", "isSelected", "name", "Lr3/j;", "nameTextAlignment", "Lu3/h;", "namePadding", "subtitle", "subtitleTextAlignment", "", "subtitleMinHeight", "subtitleMaxLines", "buttonLabel", "buttonColor", "imageRes", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemAccessibility;", "accessibility", "styleImageWidthRes", "styleImageHeightRes", "styleImageRes", "", "styleLabel", "styleFontColorRes", "styleFontStyleRes", "styleFontSizeRes", "enabled", "<init>", "(Ljava/lang/String;ZLjava/lang/String;IFLjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Object;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemAccessibility;IILjava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;IIZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4-e0LSkKk", "()I", "component4", "component5-D9Ej5fM", "()F", "component5", "component6", "component7-e0LSkKk", "component7", "component8", "()Ljava/lang/Integer;", "component9", "component10", "component11", "component12", "()Ljava/lang/Object;", "component13", "()Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemAccessibility;", "component14", "component15", "component16", "component17", "()Ljava/lang/CharSequence;", "component18", "component19", "component20", "component21", "copy-gm-oKFY", "(Ljava/lang/String;ZLjava/lang/String;IFLjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Object;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemAccessibility;IILjava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;IIZ)Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemDisplayModel;", "copy", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Z", "getName", "I", "getNameTextAlignment-e0LSkKk", "F", "getNamePadding-D9Ej5fM", "getSubtitle", "getSubtitleTextAlignment-e0LSkKk", "Ljava/lang/Integer;", "getSubtitleMinHeight", "getSubtitleMaxLines", "getButtonLabel", "getButtonColor", "Ljava/lang/Object;", "getImageRes", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemAccessibility;", "getAccessibility", "getStyleImageWidthRes", "getStyleImageHeightRes", "getStyleImageRes", "Ljava/lang/CharSequence;", "getStyleLabel", "getStyleFontColorRes", "getStyleFontStyleRes", "getStyleFontSizeRes", "getEnabled", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOptionPickerItemDisplayModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionPickerItemDisplayModel.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemDisplayModel\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,39:1\n113#2:40\n*S KotlinDebug\n*F\n+ 1 OptionPickerItemDisplayModel.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemDisplayModel\n*L\n22#1:40\n*E\n"})
public final /* data */ class OptionPickerItemDisplayModel {
    public static final int $stable = 0;
    private final OptionPickerItemAccessibility accessibility;
    private final Integer buttonColor;
    private final String buttonLabel;
    private final boolean enabled;
    private final String id;
    private final Object imageRes;
    private final boolean isSelected;
    private final String name;
    private final float namePadding;
    private final int nameTextAlignment;
    private final Integer styleFontColorRes;
    private final int styleFontSizeRes;
    private final int styleFontStyleRes;
    private final int styleImageHeightRes;
    private final Integer styleImageRes;
    private final int styleImageWidthRes;
    private final CharSequence styleLabel;
    private final String subtitle;
    private final Integer subtitleMaxLines;
    private final Integer subtitleMinHeight;
    private final int subtitleTextAlignment;

    public /* synthetic */ OptionPickerItemDisplayModel(String str, boolean z, String str2, int i, float f, String str3, int i2, Integer num, Integer num2, String str4, Integer num3, Object obj, OptionPickerItemAccessibility optionPickerItemAccessibility, int i3, int i4, Integer num4, CharSequence charSequence, Integer num5, int i5, int i6, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, i, f, str3, i2, num, num2, str4, num3, obj, optionPickerItemAccessibility, i3, i4, num4, charSequence, num5, i5, i6, z2);
    }

    /* JADX INFO: renamed from: copy-gm-oKFY$default, reason: not valid java name */
    public static /* synthetic */ OptionPickerItemDisplayModel m111copygmoKFY$default(OptionPickerItemDisplayModel optionPickerItemDisplayModel, String str, boolean z, String str2, int i, float f, String str3, int i2, Integer num, Integer num2, String str4, Integer num3, Object obj, OptionPickerItemAccessibility optionPickerItemAccessibility, int i3, int i4, Integer num4, CharSequence charSequence, Integer num5, int i5, int i6, boolean z2, int i7, Object obj2) {
        boolean z3;
        int i8;
        String str5 = (i7 & 1) != 0 ? optionPickerItemDisplayModel.id : str;
        boolean z4 = (i7 & 2) != 0 ? optionPickerItemDisplayModel.isSelected : z;
        String str6 = (i7 & 4) != 0 ? optionPickerItemDisplayModel.name : str2;
        int i9 = (i7 & 8) != 0 ? optionPickerItemDisplayModel.nameTextAlignment : i;
        float f2 = (i7 & 16) != 0 ? optionPickerItemDisplayModel.namePadding : f;
        String str7 = (i7 & 32) != 0 ? optionPickerItemDisplayModel.subtitle : str3;
        int i10 = (i7 & 64) != 0 ? optionPickerItemDisplayModel.subtitleTextAlignment : i2;
        Integer num6 = (i7 & Barcode.ITF) != 0 ? optionPickerItemDisplayModel.subtitleMinHeight : num;
        Integer num7 = (i7 & 256) != 0 ? optionPickerItemDisplayModel.subtitleMaxLines : num2;
        String str8 = (i7 & Barcode.UPC_A) != 0 ? optionPickerItemDisplayModel.buttonLabel : str4;
        Integer num8 = (i7 & Barcode.UPC_E) != 0 ? optionPickerItemDisplayModel.buttonColor : num3;
        Object obj3 = (i7 & Barcode.PDF417) != 0 ? optionPickerItemDisplayModel.imageRes : obj;
        OptionPickerItemAccessibility optionPickerItemAccessibility2 = (i7 & Barcode.AZTEC) != 0 ? optionPickerItemDisplayModel.accessibility : optionPickerItemAccessibility;
        int i11 = (i7 & 8192) != 0 ? optionPickerItemDisplayModel.styleImageWidthRes : i3;
        String str9 = str5;
        int i12 = (i7 & 16384) != 0 ? optionPickerItemDisplayModel.styleImageHeightRes : i4;
        Integer num9 = (i7 & 32768) != 0 ? optionPickerItemDisplayModel.styleImageRes : num4;
        CharSequence charSequence2 = (i7 & 65536) != 0 ? optionPickerItemDisplayModel.styleLabel : charSequence;
        Integer num10 = (i7 & 131072) != 0 ? optionPickerItemDisplayModel.styleFontColorRes : num5;
        int i13 = (i7 & 262144) != 0 ? optionPickerItemDisplayModel.styleFontStyleRes : i5;
        int i14 = (i7 & 524288) != 0 ? optionPickerItemDisplayModel.styleFontSizeRes : i6;
        if ((i7 & 1048576) != 0) {
            i8 = i14;
            z3 = optionPickerItemDisplayModel.enabled;
        } else {
            z3 = z2;
            i8 = i14;
        }
        return optionPickerItemDisplayModel.m115copygmoKFY(str9, z4, str6, i9, f2, str7, i10, num6, num7, str8, num8, obj3, optionPickerItemAccessibility2, i11, i12, num9, charSequence2, num10, i13, i8, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getButtonColor() {
        return this.buttonColor;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Object getImageRes() {
        return this.imageRes;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final OptionPickerItemAccessibility getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getStyleImageWidthRes() {
        return this.styleImageWidthRes;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getStyleImageHeightRes() {
        return this.styleImageHeightRes;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getStyleImageRes() {
        return this.styleImageRes;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CharSequence getStyleLabel() {
        return this.styleLabel;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getStyleFontColorRes() {
        return this.styleFontColorRes;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getStyleFontStyleRes() {
        return this.styleFontStyleRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getStyleFontSizeRes() {
        return this.styleFontSizeRes;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4-e0LSkKk, reason: not valid java name and from getter */
    public final int getNameTextAlignment() {
        return this.nameTextAlignment;
    }

    /* JADX INFO: renamed from: component5-D9Ej5fM, reason: not valid java name and from getter */
    public final float getNamePadding() {
        return this.namePadding;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component7-e0LSkKk, reason: not valid java name and from getter */
    public final int getSubtitleTextAlignment() {
        return this.subtitleTextAlignment;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getSubtitleMinHeight() {
        return this.subtitleMinHeight;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getSubtitleMaxLines() {
        return this.subtitleMaxLines;
    }

    /* JADX INFO: renamed from: copy-gm-oKFY, reason: not valid java name */
    public final OptionPickerItemDisplayModel m115copygmoKFY(String id, boolean isSelected, String name, int nameTextAlignment, float namePadding, String subtitle, int subtitleTextAlignment, Integer subtitleMinHeight, Integer subtitleMaxLines, String buttonLabel, Integer buttonColor, Object imageRes, OptionPickerItemAccessibility accessibility, int styleImageWidthRes, int styleImageHeightRes, Integer styleImageRes, CharSequence styleLabel, Integer styleFontColorRes, int styleFontStyleRes, int styleFontSizeRes, boolean enabled) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(name, "name");
        return new OptionPickerItemDisplayModel(id, isSelected, name, nameTextAlignment, namePadding, subtitle, subtitleTextAlignment, subtitleMinHeight, subtitleMaxLines, buttonLabel, buttonColor, imageRes, accessibility, styleImageWidthRes, styleImageHeightRes, styleImageRes, styleLabel, styleFontColorRes, styleFontStyleRes, styleFontSizeRes, enabled, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionPickerItemDisplayModel)) {
            return false;
        }
        OptionPickerItemDisplayModel optionPickerItemDisplayModel = (OptionPickerItemDisplayModel) other;
        return Intrinsics.areEqual(this.id, optionPickerItemDisplayModel.id) && this.isSelected == optionPickerItemDisplayModel.isSelected && Intrinsics.areEqual(this.name, optionPickerItemDisplayModel.name) && j.k(this.nameTextAlignment, optionPickerItemDisplayModel.nameTextAlignment) && h.l(this.namePadding, optionPickerItemDisplayModel.namePadding) && Intrinsics.areEqual(this.subtitle, optionPickerItemDisplayModel.subtitle) && j.k(this.subtitleTextAlignment, optionPickerItemDisplayModel.subtitleTextAlignment) && Intrinsics.areEqual(this.subtitleMinHeight, optionPickerItemDisplayModel.subtitleMinHeight) && Intrinsics.areEqual(this.subtitleMaxLines, optionPickerItemDisplayModel.subtitleMaxLines) && Intrinsics.areEqual(this.buttonLabel, optionPickerItemDisplayModel.buttonLabel) && Intrinsics.areEqual(this.buttonColor, optionPickerItemDisplayModel.buttonColor) && Intrinsics.areEqual(this.imageRes, optionPickerItemDisplayModel.imageRes) && Intrinsics.areEqual(this.accessibility, optionPickerItemDisplayModel.accessibility) && this.styleImageWidthRes == optionPickerItemDisplayModel.styleImageWidthRes && this.styleImageHeightRes == optionPickerItemDisplayModel.styleImageHeightRes && Intrinsics.areEqual(this.styleImageRes, optionPickerItemDisplayModel.styleImageRes) && Intrinsics.areEqual(this.styleLabel, optionPickerItemDisplayModel.styleLabel) && Intrinsics.areEqual(this.styleFontColorRes, optionPickerItemDisplayModel.styleFontColorRes) && this.styleFontStyleRes == optionPickerItemDisplayModel.styleFontStyleRes && this.styleFontSizeRes == optionPickerItemDisplayModel.styleFontSizeRes && this.enabled == optionPickerItemDisplayModel.enabled;
    }

    public final OptionPickerItemAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final Integer getButtonColor() {
        return this.buttonColor;
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getId() {
        return this.id;
    }

    public final Object getImageRes() {
        return this.imageRes;
    }

    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: getNamePadding-D9Ej5fM, reason: not valid java name */
    public final float m116getNamePaddingD9Ej5fM() {
        return this.namePadding;
    }

    /* JADX INFO: renamed from: getNameTextAlignment-e0LSkKk, reason: not valid java name */
    public final int m117getNameTextAlignmente0LSkKk() {
        return this.nameTextAlignment;
    }

    public final Integer getStyleFontColorRes() {
        return this.styleFontColorRes;
    }

    public final int getStyleFontSizeRes() {
        return this.styleFontSizeRes;
    }

    public final int getStyleFontStyleRes() {
        return this.styleFontStyleRes;
    }

    public final int getStyleImageHeightRes() {
        return this.styleImageHeightRes;
    }

    public final Integer getStyleImageRes() {
        return this.styleImageRes;
    }

    public final int getStyleImageWidthRes() {
        return this.styleImageWidthRes;
    }

    public final CharSequence getStyleLabel() {
        return this.styleLabel;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final Integer getSubtitleMaxLines() {
        return this.subtitleMaxLines;
    }

    public final Integer getSubtitleMinHeight() {
        return this.subtitleMinHeight;
    }

    /* JADX INFO: renamed from: getSubtitleTextAlignment-e0LSkKk, reason: not valid java name */
    public final int m118getSubtitleTextAlignmente0LSkKk() {
        return this.subtitleTextAlignment;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.name.hashCode()) * 31) + j.l(this.nameTextAlignment)) * 31) + h.m(this.namePadding)) * 31;
        String str = this.subtitle;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + j.l(this.subtitleTextAlignment)) * 31;
        Integer num = this.subtitleMinHeight;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.subtitleMaxLines;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.buttonLabel;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.buttonColor;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Object obj = this.imageRes;
        int iHashCode7 = (iHashCode6 + (obj == null ? 0 : obj.hashCode())) * 31;
        OptionPickerItemAccessibility optionPickerItemAccessibility = this.accessibility;
        int iHashCode8 = (((((iHashCode7 + (optionPickerItemAccessibility == null ? 0 : optionPickerItemAccessibility.hashCode())) * 31) + Integer.hashCode(this.styleImageWidthRes)) * 31) + Integer.hashCode(this.styleImageHeightRes)) * 31;
        Integer num4 = this.styleImageRes;
        int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        CharSequence charSequence = this.styleLabel;
        int iHashCode10 = (iHashCode9 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Integer num5 = this.styleFontColorRes;
        return ((((((iHashCode10 + (num5 != null ? num5.hashCode() : 0)) * 31) + Integer.hashCode(this.styleFontStyleRes)) * 31) + Integer.hashCode(this.styleFontSizeRes)) * 31) + Boolean.hashCode(this.enabled);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public String toString() {
        String str = this.id;
        boolean z = this.isSelected;
        String str2 = this.name;
        String strM = j.m(this.nameTextAlignment);
        String strN = h.n(this.namePadding);
        String str3 = this.subtitle;
        String strM2 = j.m(this.subtitleTextAlignment);
        Integer num = this.subtitleMinHeight;
        Integer num2 = this.subtitleMaxLines;
        String str4 = this.buttonLabel;
        Integer num3 = this.buttonColor;
        Object obj = this.imageRes;
        OptionPickerItemAccessibility optionPickerItemAccessibility = this.accessibility;
        int i = this.styleImageWidthRes;
        int i2 = this.styleImageHeightRes;
        Integer num4 = this.styleImageRes;
        CharSequence charSequence = this.styleLabel;
        return "OptionPickerItemDisplayModel(id=" + str + ", isSelected=" + z + ", name=" + str2 + ", nameTextAlignment=" + strM + ", namePadding=" + strN + ", subtitle=" + str3 + ", subtitleTextAlignment=" + strM2 + ", subtitleMinHeight=" + num + ", subtitleMaxLines=" + num2 + ", buttonLabel=" + str4 + ", buttonColor=" + num3 + ", imageRes=" + obj + ", accessibility=" + optionPickerItemAccessibility + ", styleImageWidthRes=" + i + ", styleImageHeightRes=" + i2 + ", styleImageRes=" + num4 + ", styleLabel=" + ((Object) charSequence) + ", styleFontColorRes=" + this.styleFontColorRes + ", styleFontStyleRes=" + this.styleFontStyleRes + ", styleFontSizeRes=" + this.styleFontSizeRes + ", enabled=" + this.enabled + ")";
    }

    private OptionPickerItemDisplayModel(String str, boolean z, String str2, int i, float f, String str3, int i2, Integer num, Integer num2, String str4, Integer num3, Object obj, OptionPickerItemAccessibility optionPickerItemAccessibility, int i3, int i4, Integer num4, CharSequence charSequence, Integer num5, int i5, int i6, boolean z2) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(str2, "name");
        this.id = str;
        this.isSelected = z;
        this.name = str2;
        this.nameTextAlignment = i;
        this.namePadding = f;
        this.subtitle = str3;
        this.subtitleTextAlignment = i2;
        this.subtitleMinHeight = num;
        this.subtitleMaxLines = num2;
        this.buttonLabel = str4;
        this.buttonColor = num3;
        this.imageRes = obj;
        this.accessibility = optionPickerItemAccessibility;
        this.styleImageWidthRes = i3;
        this.styleImageHeightRes = i4;
        this.styleImageRes = num4;
        this.styleLabel = charSequence;
        this.styleFontColorRes = num5;
        this.styleFontStyleRes = i5;
        this.styleFontSizeRes = i6;
        this.enabled = z2;
    }

    public /* synthetic */ OptionPickerItemDisplayModel(String str, boolean z, String str2, int i, float f, String str3, int i2, Integer num, Integer num2, String str4, Integer num3, Object obj, OptionPickerItemAccessibility optionPickerItemAccessibility, int i3, int i4, Integer num4, CharSequence charSequence, Integer num5, int i5, int i6, boolean z2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, (i7 & 8) != 0 ? j.b.a() : i, (i7 & 16) != 0 ? h.h(0) : f, (i7 & 32) != 0 ? null : str3, (i7 & 64) != 0 ? j.b.a() : i2, (i7 & Barcode.ITF) != 0 ? null : num, (i7 & 256) != 0 ? null : num2, (i7 & Barcode.UPC_A) != 0 ? null : str4, (i7 & Barcode.UPC_E) != 0 ? null : num3, (i7 & Barcode.PDF417) != 0 ? null : obj, optionPickerItemAccessibility, (i7 & 8192) != 0 ? d.margin_normal : i3, (i7 & 16384) != 0 ? d.margin_normal : i4, (32768 & i7) != 0 ? null : num4, (65536 & i7) != 0 ? null : charSequence, (131072 & i7) != 0 ? null : num5, (262144 & i7) != 0 ? f.twdc_font_heavy : i5, (524288 & i7) != 0 ? d.font_size_12 : i6, (i7 & 1048576) != 0 ? true : z2, null);
    }
}
