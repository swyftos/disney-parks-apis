package vu;

import androidx.compose.ui.graphics.i0;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import u3.v;
import u3.w;

/* JADX INFO: renamed from: vu.e, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b$\u0010#R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b%\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b)\u0010#R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b*\u0010\u0019R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b+\u0010#R\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b,\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b-\u0010\u0019R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100R\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u00101\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lvu/e;", "", "", "peptasiaCode", "Landroidx/compose/ui/graphics/i0;", "peptasiaColor", "Lu3/v;", "peptasiaSize", "backgroundColor", "", "title", "titleColor", "titleSize", "copy", "copyColor", "copySize", "ctaText", "", "ctaIsPrimary", "Lkotlin/Function0;", "", "onCtaButtonClicked", "<init>", "(IJJJLjava/lang/String;JJLjava/lang/String;JJLjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "h", "J", "i", "()J", "j", "a", "Ljava/lang/String;", "k", "l", "m", "b", "c", "d", "f", "Z", "e", "()Z", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ErrorScreenModel {
    public static final int $stable = 0;
    private final long backgroundColor;
    private final String copy;
    private final long copyColor;
    private final long copySize;
    private final boolean ctaIsPrimary;
    private final String ctaText;
    private final Function0<Unit> onCtaButtonClicked;
    private final int peptasiaCode;
    private final long peptasiaColor;
    private final long peptasiaSize;
    private final String title;
    private final long titleColor;
    private final long titleSize;

    public /* synthetic */ ErrorScreenModel(int i, long j, long j2, long j3, String str, long j4, long j5, String str2, long j6, long j7, String str3, boolean z, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, j2, j3, str, j4, j5, str2, j6, j7, str3, z, function0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCopy() {
        return this.copy;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getCopyColor() {
        return this.copyColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getCopySize() {
        return this.copySize;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getCtaIsPrimary() {
        return this.ctaIsPrimary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorScreenModel)) {
            return false;
        }
        ErrorScreenModel errorScreenModel = (ErrorScreenModel) other;
        return this.peptasiaCode == errorScreenModel.peptasiaCode && i0.r(this.peptasiaColor, errorScreenModel.peptasiaColor) && v.e(this.peptasiaSize, errorScreenModel.peptasiaSize) && i0.r(this.backgroundColor, errorScreenModel.backgroundColor) && Intrinsics.areEqual(this.title, errorScreenModel.title) && i0.r(this.titleColor, errorScreenModel.titleColor) && v.e(this.titleSize, errorScreenModel.titleSize) && Intrinsics.areEqual(this.copy, errorScreenModel.copy) && i0.r(this.copyColor, errorScreenModel.copyColor) && v.e(this.copySize, errorScreenModel.copySize) && Intrinsics.areEqual(this.ctaText, errorScreenModel.ctaText) && this.ctaIsPrimary == errorScreenModel.ctaIsPrimary && Intrinsics.areEqual(this.onCtaButtonClicked, errorScreenModel.onCtaButtonClicked);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    public final Function0<Unit> g() {
        return this.onCtaButtonClicked;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getPeptasiaCode() {
        return this.peptasiaCode;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.peptasiaCode) * 31) + i0.x(this.peptasiaColor)) * 31) + v.i(this.peptasiaSize)) * 31) + i0.x(this.backgroundColor)) * 31;
        String str = this.title;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + i0.x(this.titleColor)) * 31) + v.i(this.titleSize)) * 31) + this.copy.hashCode()) * 31) + i0.x(this.copyColor)) * 31) + v.i(this.copySize)) * 31;
        String str2 = this.ctaText;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.ctaIsPrimary)) * 31;
        Function0<Unit> function0 = this.onCtaButtonClicked;
        return iHashCode3 + (function0 != null ? function0.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getPeptasiaColor() {
        return this.peptasiaColor;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getPeptasiaSize() {
        return this.peptasiaSize;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getTitleColor() {
        return this.titleColor;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final long getTitleSize() {
        return this.titleSize;
    }

    public String toString() {
        return "ErrorScreenModel(peptasiaCode=" + this.peptasiaCode + ", peptasiaColor=" + i0.y(this.peptasiaColor) + ", peptasiaSize=" + v.k(this.peptasiaSize) + ", backgroundColor=" + i0.y(this.backgroundColor) + ", title=" + this.title + ", titleColor=" + i0.y(this.titleColor) + ", titleSize=" + v.k(this.titleSize) + ", copy=" + this.copy + ", copyColor=" + i0.y(this.copyColor) + ", copySize=" + v.k(this.copySize) + ", ctaText=" + this.ctaText + ", ctaIsPrimary=" + this.ctaIsPrimary + ", onCtaButtonClicked=" + this.onCtaButtonClicked + ")";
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
        this(i, j, (i2 & 4) != 0 ? w.f(72) : j2, j3, (i2 & 16) != 0 ? null : str, (i2 & 32) != 0 ? k3.a.t() : j4, (i2 & 64) != 0 ? w.f(18) : j5, str2, j6, (i2 & Barcode.UPC_A) != 0 ? w.f(14) : j7, (i2 & Barcode.UPC_E) != 0 ? null : str3, (i2 & Barcode.PDF417) != 0 ? false : z, (i2 & Barcode.AZTEC) != 0 ? null : function0, null);
    }
}
