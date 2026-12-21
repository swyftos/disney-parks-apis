package com.disney.wdpro.profile_ui.model;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.service.model.Affiliations;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AffiliationsCacheSharePreferencesImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/AffiliationsCacheSharePreferencesImpl;", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "Landroid/content/Context;", "context", "", "expirationPeriod", "<init>", "(Landroid/content/Context;J)V", "", "swid", "getAffiliationsKey", "(Ljava/lang/String;)Ljava/lang/String;", "getAffiliationsTTLKey", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "affiliations", "", "updateCache", "(Ljava/lang/String;Ljava/util/EnumSet;)V", "cleanCache", "(Ljava/lang/String;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "J", "getExpirationPeriod", "()J", "getAffiliationsTTL", "affiliationsTTL", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AffiliationsCacheSharePreferencesImpl implements AffiliationsCache {
    private static final Companion Companion = new Companion(null);
    private static final Type TYPE;
    private final Context context;
    private final long expirationPeriod;

    public AffiliationsCacheSharePreferencesImpl(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.expirationPeriod = j;
    }

    private final long getAffiliationsTTL() {
        return System.currentTimeMillis() + this.expirationPeriod;
    }

    @Override // com.disney.wdpro.profile_ui.model.AffiliationsCache
    public void updateCache(String swid, EnumSet<Affiliations.Affiliation.AffiliationType> affiliations) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(affiliations, "affiliations");
        try {
            SharedPreferenceUtility.putObject(this.context, getAffiliationsKey(swid), affiliations, TYPE);
            SharedPreferenceUtility.putLong(this.context, getAffiliationsTTLKey(swid), getAffiliationsTTL());
        } catch (Exception e) {
            DLog.d(e, "Affiliations update fail", new Object[0]);
        }
    }

    @Override // com.disney.wdpro.profile_ui.model.AffiliationsCache
    public void cleanCache(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        if (SharedPreferenceUtility.contains(this.context, getAffiliationsKey(swid))) {
            SharedPreferenceUtility.remove(this.context, getAffiliationsKey(swid));
            SharedPreferenceUtility.remove(this.context, getAffiliationsTTLKey(swid));
        }
    }

    private final String getAffiliationsKey(String swid) {
        return "AFFILIATIONS_KEY_PREFIX" + StringsKt.removeSurrounding(swid, "{", "}");
    }

    private final String getAffiliationsTTLKey(String swid) {
        return "AFFILIATIONS_TTL_KEY_PREFIX" + StringsKt.removeSurrounding(swid, "{", "}");
    }

    /* JADX INFO: compiled from: AffiliationsCacheSharePreferencesImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/AffiliationsCacheSharePreferencesImpl$Companion;", "", "<init>", "()V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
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
}
