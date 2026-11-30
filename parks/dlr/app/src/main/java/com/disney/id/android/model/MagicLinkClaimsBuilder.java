package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.ui.fragments.APUpgradesLandingFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0007\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/id/android/model/MagicLinkClaimsBuilder;", "", "<init>", "()V", "claims", "", "Lcom/disney/id/android/model/MagicLinkClaim;", "add", "key", "Lcom/disney/id/android/model/MagicLinkClaimsBuilder$Key;", "value", "", PassesResourceConstants.AffiliationConstants.NAME, "build", "", "Key", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MagicLinkClaimsBuilder {
    public static final int $stable = 8;

    @NotNull
    private final List<MagicLinkClaim> claims = new ArrayList();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/id/android/model/MagicLinkClaimsBuilder$Key;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "AgreementId", "EntitlementId", "Package", "SalesPlatform", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum Key {
        AgreementId("agreementId"),
        EntitlementId(APUpgradesLandingFragment.KEY_VISUAL_ID),
        Package("package"),
        SalesPlatform("salesPlatform");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String rawValue;

        Key(String str) {
            this.rawValue = str;
        }

        @NotNull
        public static EnumEntries<Key> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getRawValue() {
            return this.rawValue;
        }
    }

    @NotNull
    public final MagicLinkClaimsBuilder add(@NotNull Key key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.claims.add(new MagicLinkClaim(key.getRawValue(), value));
        return this;
    }

    @NotNull
    public final List<MagicLinkClaim> build() {
        return CollectionsKt.toList(this.claims);
    }

    @NotNull
    public final MagicLinkClaimsBuilder add(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, PassesResourceConstants.AffiliationConstants.NAME);
        Intrinsics.checkNotNullParameter(value, "value");
        this.claims.add(new MagicLinkClaim(name, value));
        return this;
    }
}
