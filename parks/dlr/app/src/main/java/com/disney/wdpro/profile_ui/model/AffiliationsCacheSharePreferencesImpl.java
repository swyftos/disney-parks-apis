package com.disney.wdpro.profile_ui.model;

import android.content.Context;
import com.disney.wdpro.commons.utils.x;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.service.model.Affiliations;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0018\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/AffiliationsCacheSharePreferencesImpl;", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "context", "Landroid/content/Context;", "expirationPeriod", "", "<init>", "(Landroid/content/Context;J)V", "getContext", "()Landroid/content/Context;", "getExpirationPeriod", "()J", "affiliationsTTL", "getAffiliationsTTL", "updateCache", "", "swid", "", AnalyticsConstants.AFFILIATIONS, "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getFromCache", "cleanCache", "getAffiliationsKey", "getAffiliationsTTLKey", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AffiliationsCacheSharePreferencesImpl implements AffiliationsCache {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final Type TYPE;

    @NotNull
    private final Context context;
    private final long expirationPeriod;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/AffiliationsCacheSharePreferencesImpl$Companion;", "", "<init>", "()V", "TYPE", "Ljava/lang/reflect/Type;", "getTYPE", "()Ljava/lang/reflect/Type;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Type getTYPE() {
            return AffiliationsCacheSharePreferencesImpl.TYPE;
        }

        private Companion() {
        }
    }

    static {
        Type type = new TypeToken<EnumSet<Affiliations.Affiliation.AffiliationType>>() { // from class: com.disney.wdpro.profile_ui.model.AffiliationsCacheSharePreferencesImpl$Companion$TYPE$1
        }.getType();
        Intrinsics.checkNotNull(type);
        TYPE = type;
    }

    public AffiliationsCacheSharePreferencesImpl(@NotNull Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.expirationPeriod = j;
    }

    private final String getAffiliationsKey(String swid) {
        return "AFFILIATIONS_KEY_PREFIX" + StringsKt.removeSurrounding(swid, "{", "}");
    }

    private final long getAffiliationsTTL() {
        return System.currentTimeMillis() + this.expirationPeriod;
    }

    private final String getAffiliationsTTLKey(String swid) {
        return "AFFILIATIONS_TTL_KEY_PREFIX" + StringsKt.removeSurrounding(swid, "{", "}");
    }

    @Override // com.disney.wdpro.profile_ui.model.AffiliationsCache
    public void cleanCache(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        if (x.b(this.context, getAffiliationsKey(swid))) {
            x.u(this.context, getAffiliationsKey(swid));
            x.u(this.context, getAffiliationsTTLKey(swid));
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final long getExpirationPeriod() {
        return this.expirationPeriod;
    }

    @Override // com.disney.wdpro.profile_ui.model.AffiliationsCache
    @Nullable
    public EnumSet<Affiliations.Affiliation.AffiliationType> getFromCache(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        try {
            if (x.i(this.context, getAffiliationsTTLKey(swid), -1L) >= System.currentTimeMillis()) {
                return (EnumSet) x.j(this.context, getAffiliationsKey(swid), (String) null, TYPE);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.model.AffiliationsCache
    public void updateCache(@NotNull String swid, @NotNull EnumSet<Affiliations.Affiliation.AffiliationType> affiliations) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(affiliations, AnalyticsConstants.AFFILIATIONS);
        try {
            x.q(this.context, getAffiliationsKey(swid), affiliations, TYPE);
            x.p(this.context, getAffiliationsTTLKey(swid), getAffiliationsTTL());
        } catch (Exception unused) {
        }
    }
}
