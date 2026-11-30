package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdluilib.R;
import j70.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;
import u3.v;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b8\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010&\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010(\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b'\u0010%J\u0012\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b)\u0010!J\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b.\u0010!J\u0010\u0010/\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b/\u0010#J\u0098\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0016\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b3\u0010!J\u0010\u00104\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b4\u0010#J\u001a\u00106\u001a\u00020\u00042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b6\u00107R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010:\u001a\u0004\b\u0005\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b<\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010=\u001a\u0004\b>\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010?\u001a\u0004\b@\u0010#R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010A\u001a\u0004\bB\u0010%R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010A\u001a\u0004\bC\u0010%R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\bD\u0010!R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010E\u001a\u0004\bF\u0010+R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010G\u001a\u0004\bH\u0010-R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010=\u001a\u0004\bI\u0010!R\u0017\u0010\u0016\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010?\u001a\u0004\bJ\u0010#¨\u0006K"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferSectionDisplayModel;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;", "preSelectedApplyOfferType", C4Constants.LogDomain.DEFAULT, "isDisplayBorder", "Lu3/h;", "containerVerticalPadding", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "titleTextColorRes", "Lu3/v;", "titleFontSize", "titleLineHeight", "editLabel", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferItemDisplayModel;", "applyOfferItemDisplayModelList", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferBottomSheetDisplayModel;", "applyOfferBottomSheetDisplayModel", "remarkLabel", "overlayColor", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;ZFLjava/lang/String;IJJLjava/lang/String;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferBottomSheetDisplayModel;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;", "component2", "()Z", "component3-D9Ej5fM", "()F", "component3", "component4", "()Ljava/lang/String;", "component5", "()I", "component6-XSAIIZE", "()J", "component6", "component7-XSAIIZE", "component7", "component8", "component9", "()Ljava/util/List;", "component10", "()Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferBottomSheetDisplayModel;", "component11", "component12", "copy-gG6a3AQ", "(Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;ZFLjava/lang/String;IJJLjava/lang/String;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferBottomSheetDisplayModel;Ljava/lang/String;I)Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferSectionDisplayModel;", "copy", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;", "getPreSelectedApplyOfferType", "Z", "F", "getContainerVerticalPadding-D9Ej5fM", "Ljava/lang/String;", "getTitle", "I", "getTitleTextColorRes", "J", "getTitleFontSize-XSAIIZE", "getTitleLineHeight-XSAIIZE", "getEditLabel", "Ljava/util/List;", "getApplyOfferItemDisplayModelList", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferBottomSheetDisplayModel;", "getApplyOfferBottomSheetDisplayModel", "getRemarkLabel", "getOverlayColor", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nApplyOfferSectionDisplayModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApplyOfferSectionDisplayModel.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferSectionDisplayModel\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,23:1\n113#2:24\n*S KotlinDebug\n*F\n+ 1 ApplyOfferSectionDisplayModel.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferSectionDisplayModel\n*L\n12#1:24\n*E\n"})
public final /* data */ class ApplyOfferSectionDisplayModel {
    public static final int $stable = 8;
    private final ApplyOfferBottomSheetDisplayModel applyOfferBottomSheetDisplayModel;
    private final List<ApplyOfferItemDisplayModel> applyOfferItemDisplayModelList;
    private final float containerVerticalPadding;
    private final String editLabel;
    private final boolean isDisplayBorder;
    private final int overlayColor;
    private final ApplyOfferType preSelectedApplyOfferType;
    private final String remarkLabel;
    private final String title;
    private final long titleFontSize;
    private final long titleLineHeight;
    private final int titleTextColorRes;

    public /* synthetic */ ApplyOfferSectionDisplayModel(ApplyOfferType applyOfferType, boolean z, float f, String str, int i, long j, long j2, String str2, List list, ApplyOfferBottomSheetDisplayModel applyOfferBottomSheetDisplayModel, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(applyOfferType, z, f, str, i, j, j2, str2, list, applyOfferBottomSheetDisplayModel, str3, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ApplyOfferType getPreSelectedApplyOfferType() {
        return this.preSelectedApplyOfferType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ApplyOfferBottomSheetDisplayModel getApplyOfferBottomSheetDisplayModel() {
        return this.applyOfferBottomSheetDisplayModel;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRemarkLabel() {
        return this.remarkLabel;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getOverlayColor() {
        return this.overlayColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsDisplayBorder() {
        return this.isDisplayBorder;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name and from getter */
    public final float getContainerVerticalPadding() {
        return this.containerVerticalPadding;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTitleTextColorRes() {
        return this.titleTextColorRes;
    }

    /* JADX INFO: renamed from: component6-XSAIIZE, reason: not valid java name and from getter */
    public final long getTitleFontSize() {
        return this.titleFontSize;
    }

    /* JADX INFO: renamed from: component7-XSAIIZE, reason: not valid java name and from getter */
    public final long getTitleLineHeight() {
        return this.titleLineHeight;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEditLabel() {
        return this.editLabel;
    }

    public final List<ApplyOfferItemDisplayModel> component9() {
        return this.applyOfferItemDisplayModelList;
    }

    /* JADX INFO: renamed from: copy-gG6a3AQ, reason: not valid java name */
    public final ApplyOfferSectionDisplayModel m158copygG6a3AQ(ApplyOfferType preSelectedApplyOfferType, boolean isDisplayBorder, float containerVerticalPadding, String title, int titleTextColorRes, long titleFontSize, long titleLineHeight, String editLabel, List<ApplyOfferItemDisplayModel> applyOfferItemDisplayModelList, ApplyOfferBottomSheetDisplayModel applyOfferBottomSheetDisplayModel, String remarkLabel, int overlayColor) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new ApplyOfferSectionDisplayModel(preSelectedApplyOfferType, isDisplayBorder, containerVerticalPadding, title, titleTextColorRes, titleFontSize, titleLineHeight, editLabel, applyOfferItemDisplayModelList, applyOfferBottomSheetDisplayModel, remarkLabel, overlayColor, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplyOfferSectionDisplayModel)) {
            return false;
        }
        ApplyOfferSectionDisplayModel applyOfferSectionDisplayModel = (ApplyOfferSectionDisplayModel) other;
        return Intrinsics.areEqual(this.preSelectedApplyOfferType, applyOfferSectionDisplayModel.preSelectedApplyOfferType) && this.isDisplayBorder == applyOfferSectionDisplayModel.isDisplayBorder && h.l(this.containerVerticalPadding, applyOfferSectionDisplayModel.containerVerticalPadding) && Intrinsics.areEqual(this.title, applyOfferSectionDisplayModel.title) && this.titleTextColorRes == applyOfferSectionDisplayModel.titleTextColorRes && v.e(this.titleFontSize, applyOfferSectionDisplayModel.titleFontSize) && v.e(this.titleLineHeight, applyOfferSectionDisplayModel.titleLineHeight) && Intrinsics.areEqual(this.editLabel, applyOfferSectionDisplayModel.editLabel) && Intrinsics.areEqual(this.applyOfferItemDisplayModelList, applyOfferSectionDisplayModel.applyOfferItemDisplayModelList) && Intrinsics.areEqual(this.applyOfferBottomSheetDisplayModel, applyOfferSectionDisplayModel.applyOfferBottomSheetDisplayModel) && Intrinsics.areEqual(this.remarkLabel, applyOfferSectionDisplayModel.remarkLabel) && this.overlayColor == applyOfferSectionDisplayModel.overlayColor;
    }

    public final ApplyOfferBottomSheetDisplayModel getApplyOfferBottomSheetDisplayModel() {
        return this.applyOfferBottomSheetDisplayModel;
    }

    public final List<ApplyOfferItemDisplayModel> getApplyOfferItemDisplayModelList() {
        return this.applyOfferItemDisplayModelList;
    }

    /* JADX INFO: renamed from: getContainerVerticalPadding-D9Ej5fM, reason: not valid java name */
    public final float m159getContainerVerticalPaddingD9Ej5fM() {
        return this.containerVerticalPadding;
    }

    public final String getEditLabel() {
        return this.editLabel;
    }

    public final int getOverlayColor() {
        return this.overlayColor;
    }

    public final ApplyOfferType getPreSelectedApplyOfferType() {
        return this.preSelectedApplyOfferType;
    }

    public final String getRemarkLabel() {
        return this.remarkLabel;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: getTitleFontSize-XSAIIZE, reason: not valid java name */
    public final long m160getTitleFontSizeXSAIIZE() {
        return this.titleFontSize;
    }

    /* JADX INFO: renamed from: getTitleLineHeight-XSAIIZE, reason: not valid java name */
    public final long m161getTitleLineHeightXSAIIZE() {
        return this.titleLineHeight;
    }

    public final int getTitleTextColorRes() {
        return this.titleTextColorRes;
    }

    public int hashCode() {
        ApplyOfferType applyOfferType = this.preSelectedApplyOfferType;
        int iHashCode = (((((((((((((applyOfferType == null ? 0 : applyOfferType.hashCode()) * 31) + Boolean.hashCode(this.isDisplayBorder)) * 31) + h.m(this.containerVerticalPadding)) * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.titleTextColorRes)) * 31) + v.i(this.titleFontSize)) * 31) + v.i(this.titleLineHeight)) * 31;
        String str = this.editLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<ApplyOfferItemDisplayModel> list = this.applyOfferItemDisplayModelList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        ApplyOfferBottomSheetDisplayModel applyOfferBottomSheetDisplayModel = this.applyOfferBottomSheetDisplayModel;
        int iHashCode4 = (iHashCode3 + (applyOfferBottomSheetDisplayModel == null ? 0 : applyOfferBottomSheetDisplayModel.hashCode())) * 31;
        String str2 = this.remarkLabel;
        return ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.overlayColor);
    }

    public final boolean isDisplayBorder() {
        return this.isDisplayBorder;
    }

    public String toString() {
        return "ApplyOfferSectionDisplayModel(preSelectedApplyOfferType=" + this.preSelectedApplyOfferType + ", isDisplayBorder=" + this.isDisplayBorder + ", containerVerticalPadding=" + h.n(this.containerVerticalPadding) + ", title=" + this.title + ", titleTextColorRes=" + this.titleTextColorRes + ", titleFontSize=" + v.k(this.titleFontSize) + ", titleLineHeight=" + v.k(this.titleLineHeight) + ", editLabel=" + this.editLabel + ", applyOfferItemDisplayModelList=" + this.applyOfferItemDisplayModelList + ", applyOfferBottomSheetDisplayModel=" + this.applyOfferBottomSheetDisplayModel + ", remarkLabel=" + this.remarkLabel + ", overlayColor=" + this.overlayColor + ")";
    }

    private ApplyOfferSectionDisplayModel(ApplyOfferType applyOfferType, boolean z, float f, String str, int i, long j, long j2, String str2, List<ApplyOfferItemDisplayModel> list, ApplyOfferBottomSheetDisplayModel applyOfferBottomSheetDisplayModel, String str3, int i2) {
        Intrinsics.checkNotNullParameter(str, "title");
        this.preSelectedApplyOfferType = applyOfferType;
        this.isDisplayBorder = z;
        this.containerVerticalPadding = f;
        this.title = str;
        this.titleTextColorRes = i;
        this.titleFontSize = j;
        this.titleLineHeight = j2;
        this.editLabel = str2;
        this.applyOfferItemDisplayModelList = list;
        this.applyOfferBottomSheetDisplayModel = applyOfferBottomSheetDisplayModel;
        this.remarkLabel = str3;
        this.overlayColor = i2;
    }

    public /* synthetic */ ApplyOfferSectionDisplayModel(ApplyOfferType applyOfferType, boolean z, float f, String str, int i, long j, long j2, String str2, List list, ApplyOfferBottomSheetDisplayModel applyOfferBottomSheetDisplayModel, String str3, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : applyOfferType, z, (i3 & 4) != 0 ? h.h(16) : f, str, (i3 & 16) != 0 ? c.hyperion_blue_700 : i, j, j2, str2, list, (i3 & 512) != 0 ? null : applyOfferBottomSheetDisplayModel, str3, (i3 & 2048) != 0 ? R.color.dialog_background_color_80_opacity : i2, null);
    }
}
