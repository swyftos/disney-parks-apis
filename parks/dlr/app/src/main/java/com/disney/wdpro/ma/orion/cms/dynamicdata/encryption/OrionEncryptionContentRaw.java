package com.disney.wdpro.ma.orion.cms.dynamicdata.encryption;

import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/encryption/OrionEncryptionContentRaw;", "", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "", "", "sVersion", "<init>", "(Ljava/util/Map;Ljava/lang/String;)V", "getS", "()Ljava/util/Map;", "getSVersion", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionEncryptionContentRaw {

    @NotNull
    private final Map<String, String> s;

    @NotNull
    private final String sVersion;

    public OrionEncryptionContentRaw(@NotNull Map<String, String> map, @NotNull String str) {
        Intrinsics.checkNotNullParameter(map, OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL);
        Intrinsics.checkNotNullParameter(str, "sVersion");
        this.s = map;
        this.sVersion = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionEncryptionContentRaw copy$default(OrionEncryptionContentRaw orionEncryptionContentRaw, Map map, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            map = orionEncryptionContentRaw.s;
        }
        if ((i & 2) != 0) {
            str = orionEncryptionContentRaw.sVersion;
        }
        return orionEncryptionContentRaw.copy(map, str);
    }

    @NotNull
    public final Map<String, String> component1() {
        return this.s;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSVersion() {
        return this.sVersion;
    }

    @NotNull
    public final OrionEncryptionContentRaw copy(@NotNull Map<String, String> s, @NotNull String sVersion) {
        Intrinsics.checkNotNullParameter(s, OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL);
        Intrinsics.checkNotNullParameter(sVersion, "sVersion");
        return new OrionEncryptionContentRaw(s, sVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionEncryptionContentRaw)) {
            return false;
        }
        OrionEncryptionContentRaw orionEncryptionContentRaw = (OrionEncryptionContentRaw) other;
        return Intrinsics.areEqual(this.s, orionEncryptionContentRaw.s) && Intrinsics.areEqual(this.sVersion, orionEncryptionContentRaw.sVersion);
    }

    @NotNull
    public final Map<String, String> getS() {
        return this.s;
    }

    @NotNull
    public final String getSVersion() {
        return this.sVersion;
    }

    public int hashCode() {
        return (this.s.hashCode() * 31) + this.sVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionEncryptionContentRaw(s=" + this.s + ", sVersion=" + this.sVersion + ")";
    }
}
