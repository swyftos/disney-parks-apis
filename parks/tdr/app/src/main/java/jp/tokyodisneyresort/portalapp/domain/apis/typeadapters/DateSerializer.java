package jp.tokyodisneyresort.portalapp.domain.apis.typeadapters;

import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p047q6.o;
import p047q6.p;
import p047q6.q;

/* JADX INFO: compiled from: DateSerializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/typeadapters/DateSerializer;", "Lq6/q;", "Ljava/util/Date;", "Ljava/text/SimpleDateFormat;", "dateFormat", "<init>", "(Ljava/text/SimpleDateFormat;)V", "src", "Ljava/lang/reflect/Type;", "typeOfSrc", "Lq6/p;", "context", "Lq6/k;", "c", "(Ljava/util/Date;Ljava/lang/reflect/Type;Lq6/p;)Lq6/k;", "a", "Ljava/text/SimpleDateFormat;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DateSerializer implements q<Date> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SimpleDateFormat c;
    private static final SimpleDateFormat d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SimpleDateFormat dateFormat;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.domain.apis.typeadapters.DateSerializer$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DateSerializer.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/typeadapters/DateSerializer$a;", "", "<init>", "()V", "Ljava/text/SimpleDateFormat;", "WRITING_DATE_FORMAT_TO_TIME", "Ljava/text/SimpleDateFormat;", "a", "()Ljava/text/SimpleDateFormat;", "", "OLC_WRITING_DATE_FORMAT_TO_TIME", "Ljava/lang/String;", "OLC_WRITING_DATE_FORMAT_TO_DAY", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final SimpleDateFormat a() {
            return DateSerializer.c;
        }

        private Companion() {
        }
    }

    static {
        Locale locale = Locale.JAPAN;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", locale);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        c = simpleDateFormat;
        d = new SimpleDateFormat("yyyy-MM-dd", locale);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DateSerializer() {
        SimpleDateFormat simpleDateFormat = null;
        this(simpleDateFormat, 1, simpleDateFormat);
    }

    @Override // p047q6.q
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p047q6.k a(Date src, Type typeOfSrc, p context) {
        if (src != null) {
            return new o(this.dateFormat.format(src));
        }
        return null;
    }

    public DateSerializer(SimpleDateFormat simpleDateFormat) {
        t.f(simpleDateFormat, "dateFormat");
        this.dateFormat = simpleDateFormat;
    }

    public /* synthetic */ DateSerializer(SimpleDateFormat simpleDateFormat, int i, k kVar) {
        this((i & 1) != 0 ? d : simpleDateFormat);
    }
}
