package com.disney.commerce.hkdlcommercelib.entity;

import com.couchbase.lite.internal.core.C4Constants;
import j70.c;
import j70.f;
import k3.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;
import u3.v;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0013JZ\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0011J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u0013J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u0010\u001aR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b3\u0010\u001dR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b4\u0010\u0013¨\u00065"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/entity/PreferencesSectionErrorAlertDisplayModel;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "errorLabel", C4Constants.LogDomain.DEFAULT, "errorLabelErrorColor", "errorLabelIconRes", "Lu3/h;", "errorLabelIconSize", "Lu3/v;", "errorLabelFontSize", "Lk3/d0;", "errorLabelFontType", "errorLabelFontFamily", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;FJLk3/d0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Ljava/lang/Integer;", "component4-D9Ej5fM", "()F", "component4", "component5-XSAIIZE", "()J", "component5", "component6", "()Lk3/d0;", "component7", "copy-A17yTkk", "(Ljava/lang/String;ILjava/lang/Integer;FJLk3/d0;I)Lcom/disney/commerce/hkdlcommercelib/entity/PreferencesSectionErrorAlertDisplayModel;", "copy", "toString", "hashCode", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getErrorLabel", "I", "getErrorLabelErrorColor", "Ljava/lang/Integer;", "getErrorLabelIconRes", "F", "getErrorLabelIconSize-D9Ej5fM", "J", "getErrorLabelFontSize-XSAIIZE", "Lk3/d0;", "getErrorLabelFontType", "getErrorLabelFontFamily", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPreferencesSectionErrorAlertDisplayModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferencesSectionErrorAlertDisplayModel.kt\ncom/disney/commerce/hkdlcommercelib/entity/PreferencesSectionErrorAlertDisplayModel\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,19:1\n113#2:20\n*S KotlinDebug\n*F\n+ 1 PreferencesSectionErrorAlertDisplayModel.kt\ncom/disney/commerce/hkdlcommercelib/entity/PreferencesSectionErrorAlertDisplayModel\n*L\n14#1:20\n*E\n"})
public final /* data */ class PreferencesSectionErrorAlertDisplayModel {
    public static final int $stable = 0;
    private final String errorLabel;
    private final int errorLabelErrorColor;
    private final int errorLabelFontFamily;
    private final long errorLabelFontSize;
    private final d0 errorLabelFontType;
    private final Integer errorLabelIconRes;
    private final float errorLabelIconSize;

    public /* synthetic */ PreferencesSectionErrorAlertDisplayModel(String str, int i, Integer num, float f, long j, d0 d0Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, num, f, j, d0Var, i2);
    }

    /* JADX INFO: renamed from: copy-A17yTkk$default, reason: not valid java name */
    public static /* synthetic */ PreferencesSectionErrorAlertDisplayModel m128copyA17yTkk$default(PreferencesSectionErrorAlertDisplayModel preferencesSectionErrorAlertDisplayModel, String str, int i, Integer num, float f, long j, d0 d0Var, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = preferencesSectionErrorAlertDisplayModel.errorLabel;
        }
        if ((i3 & 2) != 0) {
            i = preferencesSectionErrorAlertDisplayModel.errorLabelErrorColor;
        }
        if ((i3 & 4) != 0) {
            num = preferencesSectionErrorAlertDisplayModel.errorLabelIconRes;
        }
        if ((i3 & 8) != 0) {
            f = preferencesSectionErrorAlertDisplayModel.errorLabelIconSize;
        }
        if ((i3 & 16) != 0) {
            j = preferencesSectionErrorAlertDisplayModel.errorLabelFontSize;
        }
        if ((i3 & 32) != 0) {
            d0Var = preferencesSectionErrorAlertDisplayModel.errorLabelFontType;
        }
        if ((i3 & 64) != 0) {
            i2 = preferencesSectionErrorAlertDisplayModel.errorLabelFontFamily;
        }
        long j2 = j;
        Integer num2 = num;
        float f2 = f;
        return preferencesSectionErrorAlertDisplayModel.m131copyA17yTkk(str, i, num2, f2, j2, d0Var, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorLabel() {
        return this.errorLabel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getErrorLabelErrorColor() {
        return this.errorLabelErrorColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getErrorLabelIconRes() {
        return this.errorLabelIconRes;
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name and from getter */
    public final float getErrorLabelIconSize() {
        return this.errorLabelIconSize;
    }

    /* JADX INFO: renamed from: component5-XSAIIZE, reason: not valid java name and from getter */
    public final long getErrorLabelFontSize() {
        return this.errorLabelFontSize;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final d0 getErrorLabelFontType() {
        return this.errorLabelFontType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getErrorLabelFontFamily() {
        return this.errorLabelFontFamily;
    }

    /* JADX INFO: renamed from: copy-A17yTkk, reason: not valid java name */
    public final PreferencesSectionErrorAlertDisplayModel m131copyA17yTkk(String errorLabel, int errorLabelErrorColor, Integer errorLabelIconRes, float errorLabelIconSize, long errorLabelFontSize, d0 errorLabelFontType, int errorLabelFontFamily) {
        Intrinsics.checkNotNullParameter(errorLabelFontType, "errorLabelFontType");
        return new PreferencesSectionErrorAlertDisplayModel(errorLabel, errorLabelErrorColor, errorLabelIconRes, errorLabelIconSize, errorLabelFontSize, errorLabelFontType, errorLabelFontFamily, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferencesSectionErrorAlertDisplayModel)) {
            return false;
        }
        PreferencesSectionErrorAlertDisplayModel preferencesSectionErrorAlertDisplayModel = (PreferencesSectionErrorAlertDisplayModel) other;
        return Intrinsics.areEqual(this.errorLabel, preferencesSectionErrorAlertDisplayModel.errorLabel) && this.errorLabelErrorColor == preferencesSectionErrorAlertDisplayModel.errorLabelErrorColor && Intrinsics.areEqual(this.errorLabelIconRes, preferencesSectionErrorAlertDisplayModel.errorLabelIconRes) && h.l(this.errorLabelIconSize, preferencesSectionErrorAlertDisplayModel.errorLabelIconSize) && v.e(this.errorLabelFontSize, preferencesSectionErrorAlertDisplayModel.errorLabelFontSize) && Intrinsics.areEqual(this.errorLabelFontType, preferencesSectionErrorAlertDisplayModel.errorLabelFontType) && this.errorLabelFontFamily == preferencesSectionErrorAlertDisplayModel.errorLabelFontFamily;
    }

    public final String getErrorLabel() {
        return this.errorLabel;
    }

    public final int getErrorLabelErrorColor() {
        return this.errorLabelErrorColor;
    }

    public final int getErrorLabelFontFamily() {
        return this.errorLabelFontFamily;
    }

    /* JADX INFO: renamed from: getErrorLabelFontSize-XSAIIZE, reason: not valid java name */
    public final long m132getErrorLabelFontSizeXSAIIZE() {
        return this.errorLabelFontSize;
    }

    public final d0 getErrorLabelFontType() {
        return this.errorLabelFontType;
    }

    public final Integer getErrorLabelIconRes() {
        return this.errorLabelIconRes;
    }

    /* JADX INFO: renamed from: getErrorLabelIconSize-D9Ej5fM, reason: not valid java name */
    public final float m133getErrorLabelIconSizeD9Ej5fM() {
        return this.errorLabelIconSize;
    }

    public int hashCode() {
        String str = this.errorLabel;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.errorLabelErrorColor)) * 31;
        Integer num = this.errorLabelIconRes;
        return ((((((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + h.m(this.errorLabelIconSize)) * 31) + v.i(this.errorLabelFontSize)) * 31) + this.errorLabelFontType.hashCode()) * 31) + Integer.hashCode(this.errorLabelFontFamily);
    }

    public String toString() {
        return "PreferencesSectionErrorAlertDisplayModel(errorLabel=" + this.errorLabel + ", errorLabelErrorColor=" + this.errorLabelErrorColor + ", errorLabelIconRes=" + this.errorLabelIconRes + ", errorLabelIconSize=" + h.n(this.errorLabelIconSize) + ", errorLabelFontSize=" + v.k(this.errorLabelFontSize) + ", errorLabelFontType=" + this.errorLabelFontType + ", errorLabelFontFamily=" + this.errorLabelFontFamily + ")";
    }

    private PreferencesSectionErrorAlertDisplayModel(String str, int i, Integer num, float f, long j, d0 d0Var, int i2) {
        Intrinsics.checkNotNullParameter(d0Var, "errorLabelFontType");
        this.errorLabel = str;
        this.errorLabelErrorColor = i;
        this.errorLabelIconRes = num;
        this.errorLabelIconSize = f;
        this.errorLabelFontSize = j;
        this.errorLabelFontType = d0Var;
        this.errorLabelFontFamily = i2;
    }

    public /* synthetic */ PreferencesSectionErrorAlertDisplayModel(String str, int i, Integer num, float f, long j, d0 d0Var, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? c.hyperion_orange_700 : i, (i3 & 4) != 0 ? null : num, (i3 & 8) != 0 ? h.h(14) : f, (i3 & 16) != 0 ? w.f(16) : j, (i3 & 32) != 0 ? d0.b.f() : d0Var, (i3 & 64) != 0 ? f.twdc_font_heavy : i2, null);
    }
}
