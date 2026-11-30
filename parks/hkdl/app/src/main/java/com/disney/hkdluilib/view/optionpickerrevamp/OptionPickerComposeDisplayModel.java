package com.disney.hkdluilib.view.optionpickerrevamp;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.google.android.gms.vision.barcode.Barcode;
import j70.c;
import java.util.List;
import k3.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;
import u3.v;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bE\b\u0087\b\u0018\u00002\u00020\u0001BÑ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\r\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0004\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010!J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010!J\u0010\u0010)\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b)\u0010%J\u0010\u0010*\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b*\u0010%J\u0010\u0010-\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b.\u0010%J\u0010\u0010/\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b/\u0010%J\u0012\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010!J\u0010\u00105\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b3\u00104J\u0010\u00106\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b6\u00107J\u0010\u00109\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b8\u0010,J\u0010\u0010:\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b:\u0010#J\u0016\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019HÆ\u0003¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\b=\u0010>Jà\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\u00042\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0004\b?\u0010@J\u0010\u0010B\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bB\u0010!J\u0010\u0010C\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\bC\u0010%J\u001a\u0010E\u001a\u00020\u00042\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bE\u0010FR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010G\u001a\u0004\bH\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010I\u001a\u0004\b\u0005\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010J\u001a\u0004\bK\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010G\u001a\u0004\bL\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010G\u001a\u0004\bM\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010G\u001a\u0004\bN\u0010!R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010J\u001a\u0004\bO\u0010%R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010J\u001a\u0004\bP\u0010%R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010Q\u001a\u0004\bR\u0010,R\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010J\u001a\u0004\bS\u0010%R\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010J\u001a\u0004\bT\u0010%R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010U\u001a\u0004\bV\u00101R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010G\u001a\u0004\bW\u0010!R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010X\u001a\u0004\bY\u00104R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010Z\u001a\u0004\b[\u00107R\u0017\u0010\u0017\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0017\u0010Q\u001a\u0004\b\\\u0010,R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010I\u001a\u0004\b\u0018\u0010#R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010]\u001a\u0004\b^\u0010<R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010_\u001a\u0004\b`\u0010>¨\u0006a"}, d2 = {"Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;", "", "", NotificationCenterActivity.NOTIFICATION_ID, "", "isError", "", "numberOfRowItem", "emptyOptionLabel", "remark", "title", "titleValidColor", "titleErrorColor", "Lu3/h;", "subtitleIconSize", "subtitleValidColor", "subtitleErrorColor", "subtitleIconRes", "subtitle", "Lu3/v;", "subtitleFontSize", "Lk3/d0;", "subtitleFontType", "optionItemPaddingTop", "isOptionItemFixedWidth", "", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemDisplayModel;", "listOfOptionItem", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerAccessibility;", "accessibility", "<init>", "(Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIFIILjava/lang/Integer;Ljava/lang/String;JLk3/d0;FZLjava/util/List;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerAccessibility;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()I", "component4", "component5", "component6", "component7", "component8", "component9-D9Ej5fM", "()F", "component9", "component10", "component11", "component12", "()Ljava/lang/Integer;", "component13", "component14-XSAIIZE", "()J", "component14", "component15", "()Lk3/d0;", "component16-D9Ej5fM", "component16", "component17", "component18", "()Ljava/util/List;", "component19", "()Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerAccessibility;", "copy-c29r_Yw", "(Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIFIILjava/lang/Integer;Ljava/lang/String;JLk3/d0;FZLjava/util/List;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerAccessibility;)Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;", "copy", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Z", "I", "getNumberOfRowItem", "getEmptyOptionLabel", "getRemark", "getTitle", "getTitleValidColor", "getTitleErrorColor", "F", "getSubtitleIconSize-D9Ej5fM", "getSubtitleValidColor", "getSubtitleErrorColor", "Ljava/lang/Integer;", "getSubtitleIconRes", "getSubtitle", "J", "getSubtitleFontSize-XSAIIZE", "Lk3/d0;", "getSubtitleFontType", "getOptionItemPaddingTop-D9Ej5fM", "Ljava/util/List;", "getListOfOptionItem", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerAccessibility;", "getAccessibility", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOptionPickerComposeDisplayModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionPickerComposeDisplayModel.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,39:1\n113#2:40\n113#2:41\n*S KotlinDebug\n*F\n+ 1 OptionPickerComposeDisplayModel.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel\n*L\n28#1:40\n35#1:41\n*E\n"})
public final /* data */ class OptionPickerComposeDisplayModel {
    public static final int $stable = 0;
    private final OptionPickerAccessibility accessibility;
    private final String emptyOptionLabel;
    private final String id;
    private final boolean isError;
    private final boolean isOptionItemFixedWidth;
    private final List<OptionPickerItemDisplayModel> listOfOptionItem;
    private final int numberOfRowItem;
    private final float optionItemPaddingTop;
    private final String remark;
    private final String subtitle;
    private final int subtitleErrorColor;
    private final long subtitleFontSize;
    private final d0 subtitleFontType;
    private final Integer subtitleIconRes;
    private final float subtitleIconSize;
    private final int subtitleValidColor;
    private final String title;
    private final int titleErrorColor;
    private final int titleValidColor;

    public /* synthetic */ OptionPickerComposeDisplayModel(String str, boolean z, int i, String str2, String str3, String str4, int i2, int i3, float f, int i4, int i5, Integer num, String str5, long j, d0 d0Var, float f2, boolean z2, List list, OptionPickerAccessibility optionPickerAccessibility, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, i, str2, str3, str4, i2, i3, f, i4, i5, num, str5, j, d0Var, f2, z2, list, optionPickerAccessibility);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-c29r_Yw$default, reason: not valid java name */
    public static /* synthetic */ OptionPickerComposeDisplayModel m103copyc29r_Yw$default(OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, String str, boolean z, int i, String str2, String str3, String str4, int i2, int i3, float f, int i4, int i5, Integer num, String str5, long j, d0 d0Var, float f2, boolean z2, List list, OptionPickerAccessibility optionPickerAccessibility, int i6, Object obj) {
        OptionPickerAccessibility optionPickerAccessibility2;
        List list2;
        String str6 = (i6 & 1) != 0 ? optionPickerComposeDisplayModel.id : str;
        boolean z3 = (i6 & 2) != 0 ? optionPickerComposeDisplayModel.isError : z;
        int i7 = (i6 & 4) != 0 ? optionPickerComposeDisplayModel.numberOfRowItem : i;
        String str7 = (i6 & 8) != 0 ? optionPickerComposeDisplayModel.emptyOptionLabel : str2;
        String str8 = (i6 & 16) != 0 ? optionPickerComposeDisplayModel.remark : str3;
        String str9 = (i6 & 32) != 0 ? optionPickerComposeDisplayModel.title : str4;
        int i8 = (i6 & 64) != 0 ? optionPickerComposeDisplayModel.titleValidColor : i2;
        int i9 = (i6 & Barcode.ITF) != 0 ? optionPickerComposeDisplayModel.titleErrorColor : i3;
        float f3 = (i6 & 256) != 0 ? optionPickerComposeDisplayModel.subtitleIconSize : f;
        int i10 = (i6 & Barcode.UPC_A) != 0 ? optionPickerComposeDisplayModel.subtitleValidColor : i4;
        int i11 = (i6 & Barcode.UPC_E) != 0 ? optionPickerComposeDisplayModel.subtitleErrorColor : i5;
        Integer num2 = (i6 & Barcode.PDF417) != 0 ? optionPickerComposeDisplayModel.subtitleIconRes : num;
        String str10 = (i6 & Barcode.AZTEC) != 0 ? optionPickerComposeDisplayModel.subtitle : str5;
        String str11 = str6;
        boolean z4 = z3;
        long j2 = (i6 & 8192) != 0 ? optionPickerComposeDisplayModel.subtitleFontSize : j;
        d0 d0Var2 = (i6 & 16384) != 0 ? optionPickerComposeDisplayModel.subtitleFontType : d0Var;
        float f4 = (i6 & 32768) != 0 ? optionPickerComposeDisplayModel.optionItemPaddingTop : f2;
        boolean z5 = (i6 & 65536) != 0 ? optionPickerComposeDisplayModel.isOptionItemFixedWidth : z2;
        List list3 = (i6 & 131072) != 0 ? optionPickerComposeDisplayModel.listOfOptionItem : list;
        if ((i6 & 262144) != 0) {
            list2 = list3;
            optionPickerAccessibility2 = optionPickerComposeDisplayModel.accessibility;
        } else {
            optionPickerAccessibility2 = optionPickerAccessibility;
            list2 = list3;
        }
        return optionPickerComposeDisplayModel.m107copyc29r_Yw(str11, z4, i7, str7, str8, str9, i8, i9, f3, i10, i11, num2, str10, j2, d0Var2, f4, z5, list2, optionPickerAccessibility2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getSubtitleValidColor() {
        return this.subtitleValidColor;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getSubtitleErrorColor() {
        return this.subtitleErrorColor;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getSubtitleIconRes() {
        return this.subtitleIconRes;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component14-XSAIIZE, reason: not valid java name and from getter */
    public final long getSubtitleFontSize() {
        return this.subtitleFontSize;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final d0 getSubtitleFontType() {
        return this.subtitleFontType;
    }

    /* JADX INFO: renamed from: component16-D9Ej5fM, reason: not valid java name and from getter */
    public final float getOptionItemPaddingTop() {
        return this.optionItemPaddingTop;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsOptionItemFixedWidth() {
        return this.isOptionItemFixedWidth;
    }

    public final List<OptionPickerItemDisplayModel> component18() {
        return this.listOfOptionItem;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final OptionPickerAccessibility getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNumberOfRowItem() {
        return this.numberOfRowItem;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmptyOptionLabel() {
        return this.emptyOptionLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRemark() {
        return this.remark;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTitleValidColor() {
        return this.titleValidColor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getTitleErrorColor() {
        return this.titleErrorColor;
    }

    /* JADX INFO: renamed from: component9-D9Ej5fM, reason: not valid java name and from getter */
    public final float getSubtitleIconSize() {
        return this.subtitleIconSize;
    }

    /* JADX INFO: renamed from: copy-c29r_Yw, reason: not valid java name */
    public final OptionPickerComposeDisplayModel m107copyc29r_Yw(String id, boolean isError, int numberOfRowItem, String emptyOptionLabel, String remark, String title, int titleValidColor, int titleErrorColor, float subtitleIconSize, int subtitleValidColor, int subtitleErrorColor, Integer subtitleIconRes, String subtitle, long subtitleFontSize, d0 subtitleFontType, float optionItemPaddingTop, boolean isOptionItemFixedWidth, List<OptionPickerItemDisplayModel> listOfOptionItem, OptionPickerAccessibility accessibility) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(subtitleFontType, "subtitleFontType");
        Intrinsics.checkNotNullParameter(listOfOptionItem, "listOfOptionItem");
        return new OptionPickerComposeDisplayModel(id, isError, numberOfRowItem, emptyOptionLabel, remark, title, titleValidColor, titleErrorColor, subtitleIconSize, subtitleValidColor, subtitleErrorColor, subtitleIconRes, subtitle, subtitleFontSize, subtitleFontType, optionItemPaddingTop, isOptionItemFixedWidth, listOfOptionItem, accessibility, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionPickerComposeDisplayModel)) {
            return false;
        }
        OptionPickerComposeDisplayModel optionPickerComposeDisplayModel = (OptionPickerComposeDisplayModel) other;
        return Intrinsics.areEqual(this.id, optionPickerComposeDisplayModel.id) && this.isError == optionPickerComposeDisplayModel.isError && this.numberOfRowItem == optionPickerComposeDisplayModel.numberOfRowItem && Intrinsics.areEqual(this.emptyOptionLabel, optionPickerComposeDisplayModel.emptyOptionLabel) && Intrinsics.areEqual(this.remark, optionPickerComposeDisplayModel.remark) && Intrinsics.areEqual(this.title, optionPickerComposeDisplayModel.title) && this.titleValidColor == optionPickerComposeDisplayModel.titleValidColor && this.titleErrorColor == optionPickerComposeDisplayModel.titleErrorColor && h.l(this.subtitleIconSize, optionPickerComposeDisplayModel.subtitleIconSize) && this.subtitleValidColor == optionPickerComposeDisplayModel.subtitleValidColor && this.subtitleErrorColor == optionPickerComposeDisplayModel.subtitleErrorColor && Intrinsics.areEqual(this.subtitleIconRes, optionPickerComposeDisplayModel.subtitleIconRes) && Intrinsics.areEqual(this.subtitle, optionPickerComposeDisplayModel.subtitle) && v.e(this.subtitleFontSize, optionPickerComposeDisplayModel.subtitleFontSize) && Intrinsics.areEqual(this.subtitleFontType, optionPickerComposeDisplayModel.subtitleFontType) && h.l(this.optionItemPaddingTop, optionPickerComposeDisplayModel.optionItemPaddingTop) && this.isOptionItemFixedWidth == optionPickerComposeDisplayModel.isOptionItemFixedWidth && Intrinsics.areEqual(this.listOfOptionItem, optionPickerComposeDisplayModel.listOfOptionItem) && Intrinsics.areEqual(this.accessibility, optionPickerComposeDisplayModel.accessibility);
    }

    public final OptionPickerAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final String getEmptyOptionLabel() {
        return this.emptyOptionLabel;
    }

    public final String getId() {
        return this.id;
    }

    public final List<OptionPickerItemDisplayModel> getListOfOptionItem() {
        return this.listOfOptionItem;
    }

    public final int getNumberOfRowItem() {
        return this.numberOfRowItem;
    }

    /* JADX INFO: renamed from: getOptionItemPaddingTop-D9Ej5fM, reason: not valid java name */
    public final float m108getOptionItemPaddingTopD9Ej5fM() {
        return this.optionItemPaddingTop;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int getSubtitleErrorColor() {
        return this.subtitleErrorColor;
    }

    /* JADX INFO: renamed from: getSubtitleFontSize-XSAIIZE, reason: not valid java name */
    public final long m109getSubtitleFontSizeXSAIIZE() {
        return this.subtitleFontSize;
    }

    public final d0 getSubtitleFontType() {
        return this.subtitleFontType;
    }

    public final Integer getSubtitleIconRes() {
        return this.subtitleIconRes;
    }

    /* JADX INFO: renamed from: getSubtitleIconSize-D9Ej5fM, reason: not valid java name */
    public final float m110getSubtitleIconSizeD9Ej5fM() {
        return this.subtitleIconSize;
    }

    public final int getSubtitleValidColor() {
        return this.subtitleValidColor;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTitleErrorColor() {
        return this.titleErrorColor;
    }

    public final int getTitleValidColor() {
        return this.titleValidColor;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + Boolean.hashCode(this.isError)) * 31) + Integer.hashCode(this.numberOfRowItem)) * 31;
        String str = this.emptyOptionLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.remark;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (((((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.titleValidColor)) * 31) + Integer.hashCode(this.titleErrorColor)) * 31) + h.m(this.subtitleIconSize)) * 31) + Integer.hashCode(this.subtitleValidColor)) * 31) + Integer.hashCode(this.subtitleErrorColor)) * 31;
        Integer num = this.subtitleIconRes;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.subtitle;
        int iHashCode6 = (((((((((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + v.i(this.subtitleFontSize)) * 31) + this.subtitleFontType.hashCode()) * 31) + h.m(this.optionItemPaddingTop)) * 31) + Boolean.hashCode(this.isOptionItemFixedWidth)) * 31) + this.listOfOptionItem.hashCode()) * 31;
        OptionPickerAccessibility optionPickerAccessibility = this.accessibility;
        return iHashCode6 + (optionPickerAccessibility != null ? optionPickerAccessibility.hashCode() : 0);
    }

    public final boolean isError() {
        return this.isError;
    }

    public final boolean isOptionItemFixedWidth() {
        return this.isOptionItemFixedWidth;
    }

    public String toString() {
        return "OptionPickerComposeDisplayModel(id=" + this.id + ", isError=" + this.isError + ", numberOfRowItem=" + this.numberOfRowItem + ", emptyOptionLabel=" + this.emptyOptionLabel + ", remark=" + this.remark + ", title=" + this.title + ", titleValidColor=" + this.titleValidColor + ", titleErrorColor=" + this.titleErrorColor + ", subtitleIconSize=" + h.n(this.subtitleIconSize) + ", subtitleValidColor=" + this.subtitleValidColor + ", subtitleErrorColor=" + this.subtitleErrorColor + ", subtitleIconRes=" + this.subtitleIconRes + ", subtitle=" + this.subtitle + ", subtitleFontSize=" + v.k(this.subtitleFontSize) + ", subtitleFontType=" + this.subtitleFontType + ", optionItemPaddingTop=" + h.n(this.optionItemPaddingTop) + ", isOptionItemFixedWidth=" + this.isOptionItemFixedWidth + ", listOfOptionItem=" + this.listOfOptionItem + ", accessibility=" + this.accessibility + ")";
    }

    private OptionPickerComposeDisplayModel(String str, boolean z, int i, String str2, String str3, String str4, int i2, int i3, float f, int i4, int i5, Integer num, String str5, long j, d0 d0Var, float f2, boolean z2, List<OptionPickerItemDisplayModel> list, OptionPickerAccessibility optionPickerAccessibility) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(d0Var, "subtitleFontType");
        Intrinsics.checkNotNullParameter(list, "listOfOptionItem");
        this.id = str;
        this.isError = z;
        this.numberOfRowItem = i;
        this.emptyOptionLabel = str2;
        this.remark = str3;
        this.title = str4;
        this.titleValidColor = i2;
        this.titleErrorColor = i3;
        this.subtitleIconSize = f;
        this.subtitleValidColor = i4;
        this.subtitleErrorColor = i5;
        this.subtitleIconRes = num;
        this.subtitle = str5;
        this.subtitleFontSize = j;
        this.subtitleFontType = d0Var;
        this.optionItemPaddingTop = f2;
        this.isOptionItemFixedWidth = z2;
        this.listOfOptionItem = list;
        this.accessibility = optionPickerAccessibility;
    }

    public /* synthetic */ OptionPickerComposeDisplayModel(String str, boolean z, int i, String str2, String str3, String str4, int i2, int i3, float f, int i4, int i5, Integer num, String str5, long j, d0 d0Var, float f2, boolean z2, List list, OptionPickerAccessibility optionPickerAccessibility, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i6 & 2) != 0 ? false : z, (i6 & 4) != 0 ? 3 : i, (i6 & 8) != 0 ? null : str2, (i6 & 16) != 0 ? null : str3, (i6 & 32) != 0 ? null : str4, (i6 & 64) != 0 ? c.hyperion_slate_900 : i2, (i6 & Barcode.ITF) != 0 ? c.hyperion_orange_700 : i3, (i6 & 256) != 0 ? h.h(14) : f, (i6 & Barcode.UPC_A) != 0 ? c.hyperion_blue_600 : i4, (i6 & Barcode.UPC_E) != 0 ? c.hyperion_orange_700 : i5, (i6 & Barcode.PDF417) != 0 ? null : num, (i6 & Barcode.AZTEC) != 0 ? null : str5, (i6 & 8192) != 0 ? w.f(14) : j, (i6 & 16384) != 0 ? d0.b.f() : d0Var, (32768 & i6) != 0 ? h.h(8) : f2, (i6 & 65536) != 0 ? true : z2, list, optionPickerAccessibility, null);
    }
}
