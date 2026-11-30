package com.disney.hkdlar.utils.translations;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/hkdlar/utils/translations/HKDLARTranslations;", C4Constants.LogDomain.DEFAULT, "translations", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlar/utils/translations/HKDLARTranslation;", "<init>", "(Ljava/util/List;)V", "getTranslations", "()Ljava/util/List;", "getTranslation", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE, "key", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nHKDLARTranslations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLARTranslations.kt\ncom/disney/hkdlar/utils/translations/HKDLARTranslations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,13:1\n295#2,2:14\n*S KotlinDebug\n*F\n+ 1 HKDLARTranslations.kt\ncom/disney/hkdlar/utils/translations/HKDLARTranslations\n*L\n7#1:14,2\n*E\n"})
public final /* data */ class HKDLARTranslations {
    private final List<HKDLARTranslation> translations;

    public HKDLARTranslations(List<HKDLARTranslation> list) {
        Intrinsics.checkNotNullParameter(list, "translations");
        this.translations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HKDLARTranslations copy$default(HKDLARTranslations hKDLARTranslations, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hKDLARTranslations.translations;
        }
        return hKDLARTranslations.copy(list);
    }

    public final List<HKDLARTranslation> component1() {
        return this.translations;
    }

    public final HKDLARTranslations copy(List<HKDLARTranslation> translations) {
        Intrinsics.checkNotNullParameter(translations, "translations");
        return new HKDLARTranslations(translations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HKDLARTranslations) && Intrinsics.areEqual(this.translations, ((HKDLARTranslations) other).translations);
    }

    public final String getTranslation(String language, String key) {
        Object next;
        Map<String, String> translations;
        Intrinsics.checkNotNullParameter(language, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE);
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<T> it = this.translations.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((HKDLARTranslation) next).getLanguage(), language));
        HKDLARTranslation hKDLARTranslation = (HKDLARTranslation) next;
        if (hKDLARTranslation == null || (translations = hKDLARTranslation.getTranslations()) == null) {
            return null;
        }
        return translations.get(key);
    }

    public final List<HKDLARTranslation> getTranslations() {
        return this.translations;
    }

    public int hashCode() {
        return this.translations.hashCode();
    }

    public String toString() {
        return "HKDLARTranslations(translations=" + this.translations + ")";
    }
}
