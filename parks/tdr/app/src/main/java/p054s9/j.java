package p054s9;

import Ba.a;
import U7.c1;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: FacilityDisplayStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Ls9/j;", "", "<init>", "()V", "d", "c", "b", "a", "Ls9/j$a;", "Ls9/j$b;", "Ls9/j$c;", "Ls9/j$d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class j {
    public /* synthetic */ j(C1338k c1338k) {
        this();
    }

    /* JADX INFO: renamed from: s9.j$a, reason: from toString */
    /* JADX INFO: compiled from: FacilityDisplayStatus.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0006\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0014¨\u0006\""}, d2 = {"Ls9/j$a;", "Ls9/j;", "", "Ls9/k;", "operatingList", "", "isHiddenModifier", "", "fontSize", "<init>", "(Ljava/util/List;ZI)V", "Landroid/content/Context;", "context", "Landroid/text/SpannableString;", "a", "(Landroid/content/Context;)Landroid/text/SpannableString;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getOperatingList", "()Ljava/util/List;", "b", "Z", "()Z", "c", "I", "getFontSize", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class OpenTime extends j {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<k> operatingList;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final boolean isHiddenModifier;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final int fontSize;

        /* JADX INFO: renamed from: s9.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0185a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return a.d(((k) t).getStartAt(), ((k) t2).getStartAt());
            }
        }

        public /* synthetic */ OpenTime(List list, boolean z, int i, int i2, C1338k c1338k) {
            this(list, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? R.dimen.size_16_dp : i);
        }

        public SpannableString a(Context context) {
            List listT0;
            C1346t.f(context, "context");
            String string = context.getString(R.string.label_operation_time_separator);
            C1346t.e(string, "getString(...)");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            List<k> list = this.operatingList;
            if (list != null && (listT0 = C1321q.T0(list, new C0185a())) != null) {
                int i = 0;
                for (Object obj : listT0) {
                    int i2 = i + 1;
                    if (i < 0) {
                        C1321q.u();
                    }
                    k kVar = (k) obj;
                    int i3 = k.g(kVar, null, 1, null) ? R.color.b4 : R.color.g3;
                    Date startAt = kVar.getStartAt();
                    String string2 = context.getString(R.string.label_time);
                    C1346t.e(string2, "getString(...)");
                    String strA = M.a(startAt, string2);
                    String strA2 = kVar.a(context);
                    String string3 = context.getString(R.string.label_operation_time_modifier);
                    C1346t.e(string3, "getString(...)");
                    if (strA2.length() != 0 || !this.isHiddenModifier) {
                        strA = strA + string3 + strA2;
                    }
                    spannableStringBuilder.append((CharSequence) c1.j(strA, new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(this.fontSize)), new ForegroundColorSpan(androidx.core.content.a.c(context, i3))));
                    if (i != C1321q.m(this.operatingList)) {
                        spannableStringBuilder.append((CharSequence) c1.j(string, new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(this.fontSize)), new ForegroundColorSpan(androidx.core.content.a.c(context, R.color.b4))));
                    }
                    i = i2;
                }
            }
            return SpannableString.valueOf(spannableStringBuilder);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenTime)) {
                return false;
            }
            OpenTime openTime = (OpenTime) other;
            return C1346t.a(this.operatingList, openTime.operatingList) && this.isHiddenModifier == openTime.isHiddenModifier && this.fontSize == openTime.fontSize;
        }

        public int hashCode() {
            List<k> list = this.operatingList;
            return ((((list == null ? 0 : list.hashCode()) * 31) + Boolean.hashCode(this.isHiddenModifier)) * 31) + Integer.hashCode(this.fontSize);
        }

        public String toString() {
            return "OpenTime(operatingList=" + this.operatingList + ", isHiddenModifier=" + this.isHiddenModifier + ", fontSize=" + this.fontSize + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OpenTime(List<? extends k> list, boolean z, int i) {
            super(null);
            this.operatingList = list;
            this.isHiddenModifier = z;
            this.fontSize = i;
        }
    }

    /* JADX INFO: renamed from: s9.j$b, reason: from toString */
    /* JADX INFO: compiled from: FacilityDisplayStatus.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, d2 = {"Ls9/j$b;", "Ls9/j;", "", "message", "", "fontSize", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "Landroid/text/SpannableString;", "a", "(Landroid/content/Context;)Landroid/text/SpannableString;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessage", "b", "I", "getFontSize", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class StandbyFixed extends j {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String message;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final int fontSize;

        public /* synthetic */ StandbyFixed(String str, int i, int i2, C1338k c1338k) {
            this(str, (i2 & 2) != 0 ? R.dimen.size_13_dp : i);
        }

        public SpannableString a(Context context) {
            C1346t.f(context, "context");
            return c1.j(this.message, new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(this.fontSize)), new ForegroundColorSpan(androidx.core.content.a.c(context, R.color.b4)));
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandbyFixed)) {
                return false;
            }
            StandbyFixed standbyFixed = (StandbyFixed) other;
            return C1346t.a(this.message, standbyFixed.message) && this.fontSize == standbyFixed.fontSize;
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + Integer.hashCode(this.fontSize);
        }

        public String toString() {
            return "StandbyFixed(message=" + this.message + ", fontSize=" + this.fontSize + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StandbyFixed(String message, int i) {
            super(null);
            C1346t.f(message, "message");
            this.message = message;
            this.fontSize = i;
        }
    }

    /* JADX INFO: renamed from: s9.j$c, reason: from toString */
    /* JADX INFO: compiled from: FacilityDisplayStatus.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0012¨\u0006!"}, d2 = {"Ls9/j$c;", "Ls9/j;", "", "time", "suffix", "", "fontSize", "style", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "Landroid/content/Context;", "context", "Landroid/text/SpannableString;", "a", "(Landroid/content/Context;)Landroid/text/SpannableString;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTime", "b", "getSuffix", "c", "I", "getFontSize", "d", "getStyle", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class StandbyNormal extends j {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String time;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String suffix;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final int fontSize;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final int style;

        public /* synthetic */ StandbyNormal(String str, String str2, int i, int i2, int i3, C1338k c1338k) {
            this(str, str2, (i3 & 4) != 0 ? R.dimen.size_16_dp : i, (i3 & 8) != 0 ? 1 : i2);
        }

        public SpannableString a(Context context) {
            C1346t.f(context, "context");
            String str = this.time;
            if (str == null) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) c1.j(str, new StyleSpan(this.style), new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(this.fontSize)), new ForegroundColorSpan(androidx.core.content.a.c(context, R.color.b4))));
            spannableStringBuilder.append((CharSequence) c1.j(this.suffix, new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(this.fontSize)), new ForegroundColorSpan(androidx.core.content.a.c(context, R.color.b4))));
            return SpannableString.valueOf(spannableStringBuilder);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandbyNormal)) {
                return false;
            }
            StandbyNormal standbyNormal = (StandbyNormal) other;
            return C1346t.a(this.time, standbyNormal.time) && C1346t.a(this.suffix, standbyNormal.suffix) && this.fontSize == standbyNormal.fontSize && this.style == standbyNormal.style;
        }

        public int hashCode() {
            String str = this.time;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + this.suffix.hashCode()) * 31) + Integer.hashCode(this.fontSize)) * 31) + Integer.hashCode(this.style);
        }

        public String toString() {
            return "StandbyNormal(time=" + this.time + ", suffix=" + this.suffix + ", fontSize=" + this.fontSize + ", style=" + this.style + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StandbyNormal(String str, String suffix, int i, int i2) {
            super(null);
            C1346t.f(suffix, "suffix");
            this.time = str;
            this.suffix = suffix;
            this.fontSize = i;
            this.style = i2;
        }
    }

    /* JADX INFO: renamed from: s9.j$d, reason: from toString */
    /* JADX INFO: compiled from: FacilityDisplayStatus.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, d2 = {"Ls9/j$d;", "Ls9/j;", "", "message", "", "fontSize", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "Landroid/text/SpannableString;", "a", "(Landroid/content/Context;)Landroid/text/SpannableString;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessage", "b", "I", "getFontSize", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class StatusMessage extends j {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String message;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final int fontSize;

        public /* synthetic */ StatusMessage(String str, int i, int i2, C1338k c1338k) {
            this(str, (i2 & 2) != 0 ? R.dimen.size_13_dp : i);
        }

        public SpannableString a(Context context) {
            C1346t.f(context, "context");
            String str = this.message;
            if (str != null) {
                return c1.j(str, new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(this.fontSize)), new ForegroundColorSpan(androidx.core.content.a.c(context, R.color.b4)));
            }
            return null;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StatusMessage)) {
                return false;
            }
            StatusMessage statusMessage = (StatusMessage) other;
            return C1346t.a(this.message, statusMessage.message) && this.fontSize == statusMessage.fontSize;
        }

        public int hashCode() {
            String str = this.message;
            return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.fontSize);
        }

        public String toString() {
            return "StatusMessage(message=" + this.message + ", fontSize=" + this.fontSize + ")";
        }

        public StatusMessage(String str, int i) {
            super(null);
            this.message = str;
            this.fontSize = i;
        }
    }

    private j() {
    }
}
