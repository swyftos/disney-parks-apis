package hq;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.v;
import x3.w;

/* JADX INFO: renamed from: hq.e, reason: from toString */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u009e\u0001\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b&\u0010%R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b'\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b*\u0010%R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b+\u0010%R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b,\u0010\u001bR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b-\u0010%R\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b.\u0010%R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b/\u0010\u001bR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u00100\u001a\u0004\b1\u00102R\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u00103\u001a\u0004\b4\u00105¨\u00066"}, d2 = {"Lhq/e;", "", "", "peptasiaCode", "Landroidx/compose/ui/graphics/i0;", "peptasiaColor", "Lx3/v;", "peptasiaSize", "backgroundColor", "", AlertDialogFragment.TITLE, "titleColor", "titleSize", "copy", "copyColor", "copySize", "ctaText", "", "ctaIsPrimary", "Lkotlin/Function0;", "", "onCtaButtonClicked", "<init>", "(IJJJLjava/lang/String;JJLjava/lang/String;JJLjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(IJJJLjava/lang/String;JJLjava/lang/String;JJLjava/lang/String;ZLkotlin/jvm/functions/Function0;)Lhq/e;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "j", "J", "k", "()J", "l", "c", "Ljava/lang/String;", "m", "n", "o", "d", "e", "f", "h", "Z", "g", "()Z", "Lkotlin/jvm/functions/Function0;", "i", "()Lkotlin/jvm/functions/Function0;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ErrorScreenModel {
    public static final int $stable = 0;
    private final long backgroundColor;

    @NotNull
    private final String copy;
    private final long copyColor;
    private final long copySize;
    private final boolean ctaIsPrimary;

    @Nullable
    private final String ctaText;

    @Nullable
    private final Function0<Unit> onCtaButtonClicked;
    private final int peptasiaCode;
    private final long peptasiaColor;
    private final long peptasiaSize;

    @Nullable
    private final String title;
    private final long titleColor;
    private final long titleSize;

    public /* synthetic */ ErrorScreenModel(int i, long j, long j2, long j3, String str, long j4, long j5, String str2, long j6, long j7, String str3, boolean z, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, j2, j3, str, j4, j5, str2, j6, j7, str3, z, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ErrorScreenModel b(ErrorScreenModel errorScreenModel, int i, long j, long j2, long j3, String str, long j4, long j5, String str2, long j6, long j7, String str3, boolean z, Function0 function0, int i2, Object obj) {
        int i3 = (i2 & 1) != 0 ? errorScreenModel.peptasiaCode : i;
        return errorScreenModel.a(i3, (i2 & 2) != 0 ? errorScreenModel.peptasiaColor : j, (i2 & 4) != 0 ? errorScreenModel.peptasiaSize : j2, (i2 & 8) != 0 ? errorScreenModel.backgroundColor : j3, (i2 & 16) != 0 ? errorScreenModel.title : str, (i2 & 32) != 0 ? errorScreenModel.titleColor : j4, (i2 & 64) != 0 ? errorScreenModel.titleSize : j5, (i2 & 128) != 0 ? errorScreenModel.copy : str2, (i2 & 256) != 0 ? errorScreenModel.copyColor : j6, (i2 & 512) != 0 ? errorScreenModel.copySize : j7, (i2 & Defaults.RESPONSE_BODY_LIMIT) != 0 ? errorScreenModel.ctaText : str3, (i2 & 2048) != 0 ? errorScreenModel.ctaIsPrimary : z, (i2 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? errorScreenModel.onCtaButtonClicked : function0);
    }

    @NotNull
    public final ErrorScreenModel a(int peptasiaCode, long peptasiaColor, long peptasiaSize, long backgroundColor, @Nullable String title, long titleColor, long titleSize, @NotNull String copy, long copyColor, long copySize, @Nullable String ctaText, boolean ctaIsPrimary, @Nullable Function0<Unit> onCtaButtonClicked) {
        Intrinsics.checkNotNullParameter(copy, "copy");
        return new ErrorScreenModel(peptasiaCode, peptasiaColor, peptasiaSize, backgroundColor, title, titleColor, titleSize, copy, copyColor, copySize, ctaText, ctaIsPrimary, onCtaButtonClicked, null);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCopy() {
        return this.copy;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getCopyColor() {
        return this.copyColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorScreenModel)) {
            return false;
        }
        ErrorScreenModel errorScreenModel = (ErrorScreenModel) other;
        return this.peptasiaCode == errorScreenModel.peptasiaCode && i0.s(this.peptasiaColor, errorScreenModel.peptasiaColor) && v.e(this.peptasiaSize, errorScreenModel.peptasiaSize) && i0.s(this.backgroundColor, errorScreenModel.backgroundColor) && Intrinsics.areEqual(this.title, errorScreenModel.title) && i0.s(this.titleColor, errorScreenModel.titleColor) && v.e(this.titleSize, errorScreenModel.titleSize) && Intrinsics.areEqual(this.copy, errorScreenModel.copy) && i0.s(this.copyColor, errorScreenModel.copyColor) && v.e(this.copySize, errorScreenModel.copySize) && Intrinsics.areEqual(this.ctaText, errorScreenModel.ctaText) && this.ctaIsPrimary == errorScreenModel.ctaIsPrimary && Intrinsics.areEqual(this.onCtaButtonClicked, errorScreenModel.onCtaButtonClicked);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getCopySize() {
        return this.copySize;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getCtaIsPrimary() {
        return this.ctaIsPrimary;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.peptasiaCode) * 31) + i0.y(this.peptasiaColor)) * 31) + v.i(this.peptasiaSize)) * 31) + i0.y(this.backgroundColor)) * 31;
        String str = this.title;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + i0.y(this.titleColor)) * 31) + v.i(this.titleSize)) * 31) + this.copy.hashCode()) * 31) + i0.y(this.copyColor)) * 31) + v.i(this.copySize)) * 31;
        String str2 = this.ctaText;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.ctaIsPrimary)) * 31;
        Function0<Unit> function0 = this.onCtaButtonClicked;
        return iHashCode3 + (function0 != null ? function0.hashCode() : 0);
    }

    @Nullable
    public final Function0<Unit> i() {
        return this.onCtaButtonClicked;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getPeptasiaCode() {
        return this.peptasiaCode;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getPeptasiaColor() {
        return this.peptasiaColor;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getPeptasiaSize() {
        return this.peptasiaSize;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final long getTitleColor() {
        return this.titleColor;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getTitleSize() {
        return this.titleSize;
    }

    @NotNull
    public String toString() {
        return "ErrorScreenModel(peptasiaCode=" + this.peptasiaCode + ", peptasiaColor=" + i0.z(this.peptasiaColor) + ", peptasiaSize=" + v.k(this.peptasiaSize) + ", backgroundColor=" + i0.z(this.backgroundColor) + ", title=" + this.title + ", titleColor=" + i0.z(this.titleColor) + ", titleSize=" + v.k(this.titleSize) + ", copy=" + this.copy + ", copyColor=" + i0.z(this.copyColor) + ", copySize=" + v.k(this.copySize) + ", ctaText=" + this.ctaText + ", ctaIsPrimary=" + this.ctaIsPrimary + ", onCtaButtonClicked=" + this.onCtaButtonClicked + ")";
    }

    private ErrorScreenModel(int i, long j, long j2, long j3, String str, long j4, long j5, String str2, long j6, long j7, String str3, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str2, "copy");
        this.peptasiaCode = i;
        this.peptasiaColor = j;
        this.peptasiaSize = j2;
        this.backgroundColor = j3;
        this.title = str;
        this.titleColor = j4;
        this.titleSize = j5;
        this.copy = str2;
        this.copyColor = j6;
        this.copySize = j7;
        this.ctaText = str3;
        this.ctaIsPrimary = z;
        this.onCtaButtonClicked = function0;
    }

    public /* synthetic */ ErrorScreenModel(int i, long j, long j2, long j3, String str, long j4, long j5, String str2, long j6, long j7, String str3, boolean z, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, (i2 & 4) != 0 ? w.i(72) : j2, j3, (i2 & 16) != 0 ? null : str, (i2 & 32) != 0 ? n3.a.C() : j4, (i2 & 64) != 0 ? w.i(18) : j5, str2, j6, (i2 & 512) != 0 ? w.i(14) : j7, (i2 & Defaults.RESPONSE_BODY_LIMIT) != 0 ? null : str3, (i2 & 2048) != 0 ? false : z, (i2 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? null : function0, null);
    }
}
