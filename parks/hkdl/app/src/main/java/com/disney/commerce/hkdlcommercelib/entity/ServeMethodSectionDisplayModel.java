package com.disney.commerce.hkdlcommercelib.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdluilib.view.icontitle.IconTitleDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerComposeDisplayModel;
import j70.c;
import k3.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;
import u3.v;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b?\b\u0087\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b#\u0010 J\u0012\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0010\u0010%\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b'\u0010 J\u0012\u0010(\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010,\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010/\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b4\u00103J¶\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b5\u00106J\u0010\u00108\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b8\u0010 J\u0010\u00109\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b9\u00103J\u001a\u0010;\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b;\u0010<R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010=\u001a\u0004\b>\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010?\u001a\u0004\b@\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010A\u001a\u0004\bB\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010A\u001a\u0004\bC\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010?\u001a\u0004\bD\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010A\u001a\u0004\bE\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bF\u0010 R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010G\u001a\u0004\b\r\u0010&R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010A\u001a\u0004\bH\u0010 R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010I\u001a\u0004\bJ\u0010)R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010K\u001a\u0004\bL\u0010+R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010M\u001a\u0004\bN\u0010.R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010O\u001a\u0004\bP\u00101R\u0017\u0010\u0017\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010Q\u001a\u0004\bR\u00103R\u0017\u0010\u0018\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010Q\u001a\u0004\bS\u00103¨\u0006T"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/entity/ServeMethodSectionDisplayModel;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;", "iconTitleDisplayModel", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;", "pickupMethodOptionPickerDisplayModel", C4Constants.LogDomain.DEFAULT, "pickupMethodErrorMessage", "pickupMethodContent", "serveMethodComposeDisplayModel", "serveMethodErrorMessage", "serveMethodContent", C4Constants.LogDomain.DEFAULT, "isError", "subtitle", C4Constants.LogDomain.DEFAULT, "subtitleIconRes", "Lu3/h;", "subtitleIconSize", "Lu3/v;", "subtitleFontSize", "Lk3/d0;", "subtitleFontType", "subtitleValidColor", "subtitleErrorColor", "<init>", "(Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;FJLk3/d0;IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;", "component2", "()Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "component8", "()Z", "component9", "component10", "()Ljava/lang/Integer;", "component11-D9Ej5fM", "()F", "component11", "component12-XSAIIZE", "()J", "component12", "component13", "()Lk3/d0;", "component14", "()I", "component15", "copy-KvLFezk", "(Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;FJLk3/d0;II)Lcom/disney/commerce/hkdlcommercelib/entity/ServeMethodSectionDisplayModel;", "copy", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/hkdluilib/view/icontitle/IconTitleDisplayModel;", "getIconTitleDisplayModel", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;", "getPickupMethodOptionPickerDisplayModel", "Ljava/lang/String;", "getPickupMethodErrorMessage", "getPickupMethodContent", "getServeMethodComposeDisplayModel", "getServeMethodErrorMessage", "getServeMethodContent", "Z", "getSubtitle", "Ljava/lang/Integer;", "getSubtitleIconRes", "F", "getSubtitleIconSize-D9Ej5fM", "J", "getSubtitleFontSize-XSAIIZE", "Lk3/d0;", "getSubtitleFontType", "I", "getSubtitleValidColor", "getSubtitleErrorColor", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nServeMethodSectionDisplayModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServeMethodSectionDisplayModel.kt\ncom/disney/commerce/hkdlcommercelib/entity/ServeMethodSectionDisplayModel\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,32:1\n113#2:33\n*S KotlinDebug\n*F\n+ 1 ServeMethodSectionDisplayModel.kt\ncom/disney/commerce/hkdlcommercelib/entity/ServeMethodSectionDisplayModel\n*L\n26#1:33\n*E\n"})
public final /* data */ class ServeMethodSectionDisplayModel {
    public static final int $stable = 0;
    private final IconTitleDisplayModel iconTitleDisplayModel;
    private final boolean isError;
    private final String pickupMethodContent;
    private final String pickupMethodErrorMessage;
    private final OptionPickerComposeDisplayModel pickupMethodOptionPickerDisplayModel;
    private final OptionPickerComposeDisplayModel serveMethodComposeDisplayModel;
    private final String serveMethodContent;
    private final String serveMethodErrorMessage;
    private final String subtitle;
    private final int subtitleErrorColor;
    private final long subtitleFontSize;
    private final d0 subtitleFontType;
    private final Integer subtitleIconRes;
    private final float subtitleIconSize;
    private final int subtitleValidColor;

    public /* synthetic */ ServeMethodSectionDisplayModel(IconTitleDisplayModel iconTitleDisplayModel, OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, String str, String str2, OptionPickerComposeDisplayModel optionPickerComposeDisplayModel2, String str3, String str4, boolean z, String str5, Integer num, float f, long j, d0 d0Var, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iconTitleDisplayModel, optionPickerComposeDisplayModel, str, str2, optionPickerComposeDisplayModel2, str3, str4, z, str5, num, f, j, d0Var, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IconTitleDisplayModel getIconTitleDisplayModel() {
        return this.iconTitleDisplayModel;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getSubtitleIconRes() {
        return this.subtitleIconRes;
    }

    /* JADX INFO: renamed from: component11-D9Ej5fM, reason: not valid java name and from getter */
    public final float getSubtitleIconSize() {
        return this.subtitleIconSize;
    }

    /* JADX INFO: renamed from: component12-XSAIIZE, reason: not valid java name and from getter */
    public final long getSubtitleFontSize() {
        return this.subtitleFontSize;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final d0 getSubtitleFontType() {
        return this.subtitleFontType;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getSubtitleValidColor() {
        return this.subtitleValidColor;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getSubtitleErrorColor() {
        return this.subtitleErrorColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OptionPickerComposeDisplayModel getPickupMethodOptionPickerDisplayModel() {
        return this.pickupMethodOptionPickerDisplayModel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPickupMethodErrorMessage() {
        return this.pickupMethodErrorMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPickupMethodContent() {
        return this.pickupMethodContent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OptionPickerComposeDisplayModel getServeMethodComposeDisplayModel() {
        return this.serveMethodComposeDisplayModel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getServeMethodErrorMessage() {
        return this.serveMethodErrorMessage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getServeMethodContent() {
        return this.serveMethodContent;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: copy-KvLFezk, reason: not valid java name */
    public final ServeMethodSectionDisplayModel m137copyKvLFezk(IconTitleDisplayModel iconTitleDisplayModel, OptionPickerComposeDisplayModel pickupMethodOptionPickerDisplayModel, String pickupMethodErrorMessage, String pickupMethodContent, OptionPickerComposeDisplayModel serveMethodComposeDisplayModel, String serveMethodErrorMessage, String serveMethodContent, boolean isError, String subtitle, Integer subtitleIconRes, float subtitleIconSize, long subtitleFontSize, d0 subtitleFontType, int subtitleValidColor, int subtitleErrorColor) {
        Intrinsics.checkNotNullParameter(iconTitleDisplayModel, "iconTitleDisplayModel");
        Intrinsics.checkNotNullParameter(subtitleFontType, "subtitleFontType");
        return new ServeMethodSectionDisplayModel(iconTitleDisplayModel, pickupMethodOptionPickerDisplayModel, pickupMethodErrorMessage, pickupMethodContent, serveMethodComposeDisplayModel, serveMethodErrorMessage, serveMethodContent, isError, subtitle, subtitleIconRes, subtitleIconSize, subtitleFontSize, subtitleFontType, subtitleValidColor, subtitleErrorColor, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServeMethodSectionDisplayModel)) {
            return false;
        }
        ServeMethodSectionDisplayModel serveMethodSectionDisplayModel = (ServeMethodSectionDisplayModel) other;
        return Intrinsics.areEqual(this.iconTitleDisplayModel, serveMethodSectionDisplayModel.iconTitleDisplayModel) && Intrinsics.areEqual(this.pickupMethodOptionPickerDisplayModel, serveMethodSectionDisplayModel.pickupMethodOptionPickerDisplayModel) && Intrinsics.areEqual(this.pickupMethodErrorMessage, serveMethodSectionDisplayModel.pickupMethodErrorMessage) && Intrinsics.areEqual(this.pickupMethodContent, serveMethodSectionDisplayModel.pickupMethodContent) && Intrinsics.areEqual(this.serveMethodComposeDisplayModel, serveMethodSectionDisplayModel.serveMethodComposeDisplayModel) && Intrinsics.areEqual(this.serveMethodErrorMessage, serveMethodSectionDisplayModel.serveMethodErrorMessage) && Intrinsics.areEqual(this.serveMethodContent, serveMethodSectionDisplayModel.serveMethodContent) && this.isError == serveMethodSectionDisplayModel.isError && Intrinsics.areEqual(this.subtitle, serveMethodSectionDisplayModel.subtitle) && Intrinsics.areEqual(this.subtitleIconRes, serveMethodSectionDisplayModel.subtitleIconRes) && h.l(this.subtitleIconSize, serveMethodSectionDisplayModel.subtitleIconSize) && v.e(this.subtitleFontSize, serveMethodSectionDisplayModel.subtitleFontSize) && Intrinsics.areEqual(this.subtitleFontType, serveMethodSectionDisplayModel.subtitleFontType) && this.subtitleValidColor == serveMethodSectionDisplayModel.subtitleValidColor && this.subtitleErrorColor == serveMethodSectionDisplayModel.subtitleErrorColor;
    }

    public final IconTitleDisplayModel getIconTitleDisplayModel() {
        return this.iconTitleDisplayModel;
    }

    public final String getPickupMethodContent() {
        return this.pickupMethodContent;
    }

    public final String getPickupMethodErrorMessage() {
        return this.pickupMethodErrorMessage;
    }

    public final OptionPickerComposeDisplayModel getPickupMethodOptionPickerDisplayModel() {
        return this.pickupMethodOptionPickerDisplayModel;
    }

    public final OptionPickerComposeDisplayModel getServeMethodComposeDisplayModel() {
        return this.serveMethodComposeDisplayModel;
    }

    public final String getServeMethodContent() {
        return this.serveMethodContent;
    }

    public final String getServeMethodErrorMessage() {
        return this.serveMethodErrorMessage;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int getSubtitleErrorColor() {
        return this.subtitleErrorColor;
    }

    /* JADX INFO: renamed from: getSubtitleFontSize-XSAIIZE, reason: not valid java name */
    public final long m138getSubtitleFontSizeXSAIIZE() {
        return this.subtitleFontSize;
    }

    public final d0 getSubtitleFontType() {
        return this.subtitleFontType;
    }

    public final Integer getSubtitleIconRes() {
        return this.subtitleIconRes;
    }

    /* JADX INFO: renamed from: getSubtitleIconSize-D9Ej5fM, reason: not valid java name */
    public final float m139getSubtitleIconSizeD9Ej5fM() {
        return this.subtitleIconSize;
    }

    public final int getSubtitleValidColor() {
        return this.subtitleValidColor;
    }

    public int hashCode() {
        int iHashCode = this.iconTitleDisplayModel.hashCode() * 31;
        OptionPickerComposeDisplayModel optionPickerComposeDisplayModel = this.pickupMethodOptionPickerDisplayModel;
        int iHashCode2 = (iHashCode + (optionPickerComposeDisplayModel == null ? 0 : optionPickerComposeDisplayModel.hashCode())) * 31;
        String str = this.pickupMethodErrorMessage;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pickupMethodContent;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        OptionPickerComposeDisplayModel optionPickerComposeDisplayModel2 = this.serveMethodComposeDisplayModel;
        int iHashCode5 = (iHashCode4 + (optionPickerComposeDisplayModel2 == null ? 0 : optionPickerComposeDisplayModel2.hashCode())) * 31;
        String str3 = this.serveMethodErrorMessage;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.serveMethodContent;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.isError)) * 31;
        String str5 = this.subtitle;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.subtitleIconRes;
        return ((((((((((iHashCode8 + (num != null ? num.hashCode() : 0)) * 31) + h.m(this.subtitleIconSize)) * 31) + v.i(this.subtitleFontSize)) * 31) + this.subtitleFontType.hashCode()) * 31) + Integer.hashCode(this.subtitleValidColor)) * 31) + Integer.hashCode(this.subtitleErrorColor);
    }

    public final boolean isError() {
        return this.isError;
    }

    public String toString() {
        return "ServeMethodSectionDisplayModel(iconTitleDisplayModel=" + this.iconTitleDisplayModel + ", pickupMethodOptionPickerDisplayModel=" + this.pickupMethodOptionPickerDisplayModel + ", pickupMethodErrorMessage=" + this.pickupMethodErrorMessage + ", pickupMethodContent=" + this.pickupMethodContent + ", serveMethodComposeDisplayModel=" + this.serveMethodComposeDisplayModel + ", serveMethodErrorMessage=" + this.serveMethodErrorMessage + ", serveMethodContent=" + this.serveMethodContent + ", isError=" + this.isError + ", subtitle=" + this.subtitle + ", subtitleIconRes=" + this.subtitleIconRes + ", subtitleIconSize=" + h.n(this.subtitleIconSize) + ", subtitleFontSize=" + v.k(this.subtitleFontSize) + ", subtitleFontType=" + this.subtitleFontType + ", subtitleValidColor=" + this.subtitleValidColor + ", subtitleErrorColor=" + this.subtitleErrorColor + ")";
    }

    private ServeMethodSectionDisplayModel(IconTitleDisplayModel iconTitleDisplayModel, OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, String str, String str2, OptionPickerComposeDisplayModel optionPickerComposeDisplayModel2, String str3, String str4, boolean z, String str5, Integer num, float f, long j, d0 d0Var, int i, int i2) {
        Intrinsics.checkNotNullParameter(iconTitleDisplayModel, "iconTitleDisplayModel");
        Intrinsics.checkNotNullParameter(d0Var, "subtitleFontType");
        this.iconTitleDisplayModel = iconTitleDisplayModel;
        this.pickupMethodOptionPickerDisplayModel = optionPickerComposeDisplayModel;
        this.pickupMethodErrorMessage = str;
        this.pickupMethodContent = str2;
        this.serveMethodComposeDisplayModel = optionPickerComposeDisplayModel2;
        this.serveMethodErrorMessage = str3;
        this.serveMethodContent = str4;
        this.isError = z;
        this.subtitle = str5;
        this.subtitleIconRes = num;
        this.subtitleIconSize = f;
        this.subtitleFontSize = j;
        this.subtitleFontType = d0Var;
        this.subtitleValidColor = i;
        this.subtitleErrorColor = i2;
    }

    public /* synthetic */ ServeMethodSectionDisplayModel(IconTitleDisplayModel iconTitleDisplayModel, OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, String str, String str2, OptionPickerComposeDisplayModel optionPickerComposeDisplayModel2, String str3, String str4, boolean z, String str5, Integer num, float f, long j, d0 d0Var, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(iconTitleDisplayModel, (i3 & 2) != 0 ? null : optionPickerComposeDisplayModel, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : optionPickerComposeDisplayModel2, (i3 & 32) != 0 ? null : str3, (i3 & 64) != 0 ? null : str4, (i3 & 128) != 0 ? false : z, (i3 & 256) != 0 ? null : str5, (i3 & 512) != 0 ? Integer.valueOf(R.drawable.icon_alert) : num, (i3 & 1024) != 0 ? h.h(16) : f, (i3 & 2048) != 0 ? w.f(16) : j, (i3 & C4Constants.DocumentFlags.EXISTS) != 0 ? d0.b.b() : d0Var, (i3 & 8192) != 0 ? c.hyperion_blue_600 : i, (i3 & 16384) != 0 ? c.hyperion_orange_700 : i2, null);
    }
}
