package jp.tokyodisneyresort.portalapp.utils;

import android.content.res.Resources;
import java.util.Locale;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MultilingualUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/c0;", "", "<init>", "()V", "Ljava/util/Locale;", "a", "()Ljava/util/Locale;", "", "c", "()Z", "", "b", "()Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1274c0 {
    public static final C1274c0 a = new C1274c0();

    private C1274c0() {
    }

    private final Locale a() {
        return j0.f.a(Resources.getSystem().getConfiguration()).c(0);
    }

    public final String b() {
        Locale localeA = a();
        String language = localeA != null ? localeA.getLanguage() : null;
        Locale locale = Locale.ENGLISH;
        if (!C1346t.a(language, locale.getLanguage()) && !C1346t.a(language, Locale.JAPANESE.getLanguage())) {
            String language2 = locale.getLanguage();
            C1346t.e(language2, "getLanguage(...)");
            return language2;
        }
        if (language == null) {
            language = locale.getLanguage();
        }
        C1346t.c(language);
        return language;
    }

    public final boolean c() {
        Locale localeA = a();
        return C1346t.a(localeA != null ? localeA.getLanguage() : null, Locale.JAPANESE.getLanguage());
    }
}
