package com.disney.id.android.core.configuration;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.id.android.Config;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b1\b\u0086\u0081\u0002\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00013B#\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2¨\u00064"}, d2 = {"Lcom/disney/id/android/core/configuration/Language;", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.CODE, C4Constants.LogDomain.DEFAULT, "legacyOneId", "legacyStreaming", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getLegacyOneId", "getLegacyStreaming", "AR_XX", "BG_BG", "CS_CZ", "DA_DK", "DE_DE", "EL_GR", "EN_AU", "EN_UK", "EN_US", "ES_ES", "ES_LA", "FI_FI", "FR_CA", "FR_FR", "HE_IL", "HU_HU", "ID_ID", "IT_IT", "JA_JP", "KO_KR", "MS_MY", "NL_BE", "NL_NL", "NN_NO", "PL_PL", "PT_BR", "PT_PT", "RO_RO", "RU_RU", "SK_SK", "SR_RS", "SV_SE", "TH_TH", "TL_PH", "TR_TR", "VI_VN", "ZH_CN", "ZH_HK", "ZH_TW", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum Language {
    AR_XX("ar-XX", "ar-AR", "ar"),
    BG_BG("bg-BG", "bg-BG", null),
    CS_CZ("cs-CZ", "cs-CZ", "cs"),
    DA_DK("da-DK", "da-DK", "da"),
    DE_DE("de-DE", "de-DE", "de"),
    EL_GR("el-GR", "el-GR", "el"),
    EN_AU("en-AU", "en-AU", "en"),
    EN_UK("en-UK", "en-GB", "en-GB"),
    EN_US(Config.LANGUAGE_DEFAULT, Config.LANGUAGE_DEFAULT, null),
    ES_ES("es-ES", "es-ES", "es-ES"),
    ES_LA("es-LA", "es-LA", "es-419"),
    FI_FI("fi-FI", "fi-FI", "fi"),
    FR_CA("fr-CA", "fr-CA", "fr-CA"),
    FR_FR("fr-FR", "fr-FR", "fr-FR"),
    HE_IL("he-IL", "he-IL", "he"),
    HU_HU("hu-HU", "hu-HU", "hu"),
    ID_ID("id-ID", "id-ID", MethodChannelParams.ID),
    IT_IT("it-IT", "it-IT", "it"),
    JA_JP("ja-JP", "ja-JP", "ja"),
    KO_KR("ko-KR", "ko-KR", "ko"),
    MS_MY("ms-MY", "ms-MY", "ms"),
    NL_BE("nl-BE", "nl-BE", "nl"),
    NL_NL("nl-NL", "nl-NL", null),
    NN_NO("nn-NO", "nn-NO", "no"),
    PL_PL("pl-PL", "pl-PL", "pl"),
    PT_BR("pt-BR", "pt-BR", "pt-BR"),
    PT_PT("pt-PT", "pt-PT", "pt-PT"),
    RO_RO("ro-RO", "ro-RO", "ro"),
    RU_RU("ru-RU", "ru-RU", null),
    SK_SK("sk-SK", "sk-SK", "sk"),
    SR_RS("sr-RS", "sr-RS", null),
    SV_SE("sv-SE", "sv-SE", "sv"),
    TH_TH("th-TH", "th-TH", "th"),
    TL_PH("tl-PH", "tl-PH", null),
    TR_TR("tr-TR", "tr-TR", "tr"),
    VI_VN("vi-VN", "vi-VN", null),
    ZH_CN("zh-CN", "zh-CN", "zh-Hans"),
    ZH_HK("zh-HK", "zh-HK", "zh-HK"),
    ZH_TW("zh-TW", "zh-TW", "zh-Hant");


    @NotNull
    private final String code;

    @NotNull
    private final String legacyOneId;

    @Nullable
    private final String legacyStreaming;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/disney/id/android/core/configuration/Language$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "fromCode", "Lcom/disney/id/android/core/configuration/Language;", SensitiveDataObfuscator.SharedKeys.CODE, C4Constants.LogDomain.DEFAULT, "fromLegacyOneId", "legacyOneId", "fromLegacyStreaming", "legacyStreaming", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nLanguage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Language.kt\ncom/disney/id/android/core/configuration/Language$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1#2:273\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final Language fromCode(@NotNull String code) {
            Object next;
            Intrinsics.checkNotNullParameter(code, SensitiveDataObfuscator.SharedKeys.CODE);
            Iterator it = Language.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Language) next).getCode(), code)) {
                    return (Language) next;
                }
            }
            next = null;
            return (Language) next;
        }

        @Nullable
        public final Language fromLegacyOneId(@NotNull String legacyOneId) {
            Object next;
            Intrinsics.checkNotNullParameter(legacyOneId, "legacyOneId");
            Iterator it = Language.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Language) next).getLegacyOneId(), legacyOneId)) {
                    return (Language) next;
                }
            }
            next = null;
            return (Language) next;
        }

        @Nullable
        public final Language fromLegacyStreaming(@NotNull String legacyStreaming) {
            Object next;
            Intrinsics.checkNotNullParameter(legacyStreaming, "legacyStreaming");
            Iterator it = Language.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Language) next).getLegacyStreaming(), legacyStreaming)) {
                    return (Language) next;
                }
            }
            next = null;
            return (Language) next;
        }

        private Companion() {
        }
    }

    Language(String str, String str2, String str3) {
        this.code = str;
        this.legacyOneId = str2;
        this.legacyStreaming = str3;
    }

    @NotNull
    public static EnumEntries<Language> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getLegacyOneId() {
        return this.legacyOneId;
    }

    @Nullable
    public final String getLegacyStreaming() {
        return this.legacyStreaming;
    }
}
