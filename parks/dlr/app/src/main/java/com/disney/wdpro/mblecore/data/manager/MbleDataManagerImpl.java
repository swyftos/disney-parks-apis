package com.disney.wdpro.mblecore.data.manager;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.data.storage.MbleTokenEntity;
import com.disney.wdpro.mblecore.data.storage.TokenDao;
import com.disney.wdpro.mblecore.data.storage.TokenDatabase;
import com.disney.wdpro.mblecore.utils.AdvertisementUtils;
import com.disney.wdpro.mblecore.utils.RandomNumberUtils;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001+B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J9\u0010\u0015\u001a\u00020\u00162\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0017J\b\u0010!\u001a\u00020\u0013H\u0016J\b\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010&\u001a\u00020%H\u0002J\u0010\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0013H\u0002J\b\u0010)\u001a\u00020*H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006,"}, d2 = {"Lcom/disney/wdpro/mblecore/data/manager/MbleDataManagerImpl;", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager;", "context", "Landroid/content/Context;", "mbleCoreToggles", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "mbleCoreLogger", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "getContext", "()Landroid/content/Context;", "getMbleCoreToggles", "()Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "isValidUser", "", "swid", "", "isValidTokensAvailable", "saveTokenIdList", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$SaveTokenIdListEvent;", "tokenIdList", "", "expirationTTL", "", "dropTTL", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$SaveTokenIdListEvent;", "getRandomUnusedToken", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$UnusedTokenEvent;", "clearTokenData", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$ClearTokenDataEvent;", "getLastFetchPeriodInHours", "getTokenDao", "Lcom/disney/wdpro/mblecore/data/storage/TokenDao;", "updateStoredDataSwidAndTimestamp", "", "removeStoredDataSwidAndTimestamp", "getSwidHash", "userSwid", "getSharedPref", "Landroid/content/SharedPreferences;", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleDataManagerImpl implements MbleDataManager {
    private static final int DATA_VALIDITY_DEFAULT_TIMEOUT_HOURS = 24;

    @NotNull
    private static final String MBLE_SHARED_PREF_FILE = "mble_shared_pref";

    @NotNull
    private static final String SHARED_PREF_KEY_SWID_ID = "SHARED_PREF_KEY_SWID_ID";

    @NotNull
    private static final String SHARED_PREF_KEY_TIMESTAMP = "SHARED_PREF_KEY_TIMESTAMP";

    @NotNull
    private final Context context;

    @NotNull
    private final MbleCoreLogger mbleCoreLogger;

    @NotNull
    private final MbleCoreToggles mbleCoreToggles;

    @Inject
    public MbleDataManagerImpl(@NotNull Context context, @NotNull MbleCoreToggles mbleCoreToggles, @NotNull MbleCoreLogger mbleCoreLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mbleCoreToggles, "mbleCoreToggles");
        Intrinsics.checkNotNullParameter(mbleCoreLogger, "mbleCoreLogger");
        this.context = context;
        this.mbleCoreToggles = mbleCoreToggles;
        this.mbleCoreLogger = mbleCoreLogger;
    }

    private final SharedPreferences getSharedPref() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(MBLE_SHARED_PREF_FILE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    private final String getSwidHash(String userSwid) {
        return String.valueOf(userSwid.hashCode());
    }

    private final TokenDao getTokenDao() {
        return TokenDatabase.INSTANCE.getInstance(this.context).tokenDao();
    }

    private final void removeStoredDataSwidAndTimestamp() {
        getSharedPref().edit().remove(SHARED_PREF_KEY_SWID_ID).remove(SHARED_PREF_KEY_TIMESTAMP).apply();
    }

    private final void updateStoredDataSwidAndTimestamp(String swid) {
        getSharedPref().edit().putString(SHARED_PREF_KEY_SWID_ID, getSwidHash(swid)).putLong(SHARED_PREF_KEY_TIMESTAMP, Calendar.getInstance().getTimeInMillis()).apply();
    }

    @Override // com.disney.wdpro.mblecore.data.manager.MbleDataManager
    @UIEvent
    @NotNull
    public MbleDataManager.ClearTokenDataEvent clearTokenData() {
        MbleDataManager.ClearTokenDataEvent clearTokenDataEvent = new MbleDataManager.ClearTokenDataEvent();
        getTokenDao().deleteAll();
        removeStoredDataSwidAndTimestamp();
        clearTokenDataEvent.setResult(true);
        return clearTokenDataEvent;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.mblecore.data.manager.MbleDataManager
    @NotNull
    public String getLastFetchPeriodInHours() {
        return String.valueOf(Calendar.getInstance().getTimeInMillis() - getSharedPref().getLong(SHARED_PREF_KEY_TIMESTAMP, 0L));
    }

    @NotNull
    public final MbleCoreLogger getMbleCoreLogger() {
        return this.mbleCoreLogger;
    }

    @NotNull
    public final MbleCoreToggles getMbleCoreToggles() {
        return this.mbleCoreToggles;
    }

    @Override // com.disney.wdpro.mblecore.data.manager.MbleDataManager
    @NotNull
    public MbleDataManager.UnusedTokenEvent getRandomUnusedToken() {
        MbleDataManager.UnusedTokenEvent unusedTokenEvent = new MbleDataManager.UnusedTokenEvent();
        TokenDao tokenDao = getTokenDao();
        List<MbleTokenEntity> listLoadAllUnusedIds = tokenDao.loadAllUnusedIds();
        if (listLoadAllUnusedIds.isEmpty()) {
            AdvertisementUtils advertisementUtils = AdvertisementUtils.INSTANCE;
            advertisementUtils.showLog("No more unused tokens available.", this.mbleCoreLogger);
            List<MbleTokenEntity> all = tokenDao.getAll();
            advertisementUtils.showLog("No. of unused token " + all.size() + ".", this.mbleCoreLogger);
            if (!all.isEmpty()) {
                Iterator<MbleTokenEntity> it = all.iterator();
                while (it.hasNext()) {
                    it.next().setUsed(false);
                }
                tokenDao.updateAll(all.subList(0, all.size()));
            }
            listLoadAllUnusedIds = all;
        }
        if (!listLoadAllUnusedIds.isEmpty()) {
            int size = listLoadAllUnusedIds.size() - 1;
            int between = RandomNumberUtils.INSTANCE.getBetween(0, size);
            AdvertisementUtils advertisementUtils2 = AdvertisementUtils.INSTANCE;
            advertisementUtils2.showLog(" Token Index : " + between + ".");
            if (between >= 0 && between <= size) {
                MbleTokenEntity mbleTokenEntity = listLoadAllUnusedIds.get(between);
                unusedTokenEvent.setResult(MapsKt.hashMapOf(new Pair[]{TuplesKt.to("token", mbleTokenEntity.getToken()), TuplesKt.to("tokenIndex", String.valueOf(between + 1)), TuplesKt.to("expirationTTL", AdvertisementUtils.timestampToDateTime$default(advertisementUtils2, mbleTokenEntity.getExpirationTTL(), null, 2, null)), TuplesKt.to("dropTTL", AdvertisementUtils.timestampToDateTime$default(advertisementUtils2, mbleTokenEntity.getDropTTL(), null, 2, null))}));
                mbleTokenEntity.setUsed(true);
                tokenDao.update(mbleTokenEntity);
            }
        }
        return unusedTokenEvent;
    }

    @Override // com.disney.wdpro.mblecore.data.manager.MbleDataManager
    public boolean isValidTokensAvailable(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        SharedPreferences sharedPref = getSharedPref();
        if (!isValidUser(swid)) {
            return false;
        }
        long j = sharedPref.getLong(SHARED_PREF_KEY_TIMESTAMP, 0L);
        int refreshTokenListTimePeriodHours = this.mbleCoreToggles.getRefreshTokenListTimePeriodHours();
        if (refreshTokenListTimePeriodHours <= 0) {
            refreshTokenListTimePeriodHours = DATA_VALIDITY_DEFAULT_TIMEOUT_HOURS;
        }
        return !((((Calendar.getInstance().getTimeInMillis() - j) > x.I(refreshTokenListTimePeriodHours) ? 1 : ((Calendar.getInstance().getTimeInMillis() - j) == x.I(refreshTokenListTimePeriodHours) ? 0 : -1)) > 0) | Long.valueOf(j).equals(0));
    }

    @Override // com.disney.wdpro.mblecore.data.manager.MbleDataManager
    public boolean isValidUser(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        String string = getSharedPref().getString(SHARED_PREF_KEY_SWID_ID, "");
        return (string == null || string.length() == 0 || !Intrinsics.areEqual(string, getSwidHash(swid))) ? false : true;
    }

    @Override // com.disney.wdpro.mblecore.data.manager.MbleDataManager
    @NotNull
    public MbleDataManager.SaveTokenIdListEvent saveTokenIdList(@NotNull List<String> tokenIdList, @Nullable Long expirationTTL, @Nullable Long dropTTL, @NotNull String swid) {
        Intrinsics.checkNotNullParameter(tokenIdList, "tokenIdList");
        Intrinsics.checkNotNullParameter(swid, "swid");
        MbleDataManager.SaveTokenIdListEvent saveTokenIdListEvent = new MbleDataManager.SaveTokenIdListEvent();
        if (!((swid.length() == 0) | tokenIdList.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            for (String str : tokenIdList) {
                if (str != null && str.length() != 0 && expirationTTL != null && dropTTL != null) {
                    arrayList.add(new MbleTokenEntity(str, false, expirationTTL.longValue(), dropTTL.longValue(), 2, null));
                }
            }
            if (!arrayList.isEmpty()) {
                TokenDao tokenDao = getTokenDao();
                Iterator<MbleTokenEntity> it = tokenDao.getAll().iterator();
                while (it.hasNext()) {
                    tokenDao.deleteOne(it.next());
                }
                tokenDao.insertAll(arrayList);
                updateStoredDataSwidAndTimestamp(swid);
                saveTokenIdListEvent.setResult(true);
            }
        }
        return saveTokenIdListEvent;
    }
}
