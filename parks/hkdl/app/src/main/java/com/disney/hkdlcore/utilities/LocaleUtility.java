package com.disney.hkdlcore.utilities;

import android.content.res.Resources;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r¨\u0006\u000f"}, d2 = {"Lcom/disney/hkdlcore/utilities/LocaleUtility;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getAllSupportedLocales", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "isAPICall", C4Constants.LogDomain.DEFAULT, "getLanguageParam", "getLocaleForUrl", "getLocale", "localeType", "Lcom/disney/hkdlcore/utilities/LocaleUtility$LocaleType;", "LocaleType", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocaleUtility {
    public static final int $stable = 0;
    public static final LocaleUtility INSTANCE = new LocaleUtility();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/hkdlcore/utilities/LocaleUtility$LocaleType;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "LocaleTypeV1", "LocaleTypeV2", "APICall", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum LocaleType {
        LocaleTypeV1,
        LocaleTypeV2,
        APICall;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LocaleType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LocaleType.values().length];
            try {
                iArr[LocaleType.LocaleTypeV1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocaleType.LocaleTypeV2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LocaleType.APICall.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private LocaleUtility() {
    }

    public static /* synthetic */ List getAllSupportedLocales$default(LocaleUtility localeUtility, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return localeUtility.getAllSupportedLocales(z);
    }

    public static /* synthetic */ String getLocale$default(LocaleUtility localeUtility, LocaleType localeType, int i, Object obj) {
        if ((i & 1) != 0) {
            localeType = LocaleType.LocaleTypeV1;
        }
        return localeUtility.getLocale(localeType);
    }

    public final List<String> getAllSupportedLocales(boolean isAPICall) {
        return CollectionsKt.listOf(new String[]{isAPICall ? "en" : C4Constants.LogDomain.DEFAULT, "ja", "ko", "zh-cn", "zh-hk"});
    }

    public final String getLanguageParam() {
        if (getLocale$default(this, null, 1, null).length() == 0) {
            return C4Constants.LogDomain.DEFAULT;
        }
        return "/" + getLocale$default(this, null, 1, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String getLocale(LocaleType localeType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(localeType, "localeType");
        String string = Resources.getSystem().getConfiguration().getLocales().get(0).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.contains$default(lowerCase, "zh", false, 2, (Object) null)) {
            if (StringsKt.contains$default(lowerCase, "hans", false, 2, (Object) null)) {
                return "zh-cn";
            }
            return (StringsKt.contains$default(lowerCase, "hant", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "_hk", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "_tw", false, 2, (Object) null)) ? "zh-hk" : "zh-cn";
        }
        if (StringsKt.contains$default(lowerCase, "ja", false, 2, (Object) null)) {
            return "ja";
        }
        if (StringsKt.contains$default(lowerCase, "ko", false, 2, (Object) null)) {
            return "ko";
        }
        int i = WhenMappings.$EnumSwitchMapping$0[localeType.ordinal()];
        if (i == 1) {
            return C4Constants.LogDomain.DEFAULT;
        }
        if (i == 2) {
            return "en_US";
        }
        if (i == 3) {
            return "en";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String getLocaleForUrl() {
        if (getLocale$default(this, null, 1, null).length() == 0) {
            return C4Constants.LogDomain.DEFAULT;
        }
        return getLocale$default(this, null, 1, null) + "/";
    }
}
