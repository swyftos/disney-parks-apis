package com.disney.hkdlar.utils.translations;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/hkdlar/utils/translations/HKDLARTranslation;", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE, C4Constants.LogDomain.DEFAULT, "translations", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getLanguage", "()Ljava/lang/String;", "getTranslations", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class HKDLARTranslation {
    private final String language;
    private final Map<String, String> translations;

    public HKDLARTranslation(String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE);
        Intrinsics.checkNotNullParameter(map, "translations");
        this.language = str;
        this.translations = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HKDLARTranslation copy$default(HKDLARTranslation hKDLARTranslation, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hKDLARTranslation.language;
        }
        if ((i & 2) != 0) {
            map = hKDLARTranslation.translations;
        }
        return hKDLARTranslation.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public final Map<String, String> component2() {
        return this.translations;
    }

    public final HKDLARTranslation copy(String language, Map<String, String> translations) {
        Intrinsics.checkNotNullParameter(language, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE);
        Intrinsics.checkNotNullParameter(translations, "translations");
        return new HKDLARTranslation(language, translations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HKDLARTranslation)) {
            return false;
        }
        HKDLARTranslation hKDLARTranslation = (HKDLARTranslation) other;
        return Intrinsics.areEqual(this.language, hKDLARTranslation.language) && Intrinsics.areEqual(this.translations, hKDLARTranslation.translations);
    }

    public final String getLanguage() {
        return this.language;
    }

    public final Map<String, String> getTranslations() {
        return this.translations;
    }

    public int hashCode() {
        return (this.language.hashCode() * 31) + this.translations.hashCode();
    }

    public String toString() {
        return "HKDLARTranslation(language=" + this.language + ", translations=" + this.translations + ")";
    }
}
