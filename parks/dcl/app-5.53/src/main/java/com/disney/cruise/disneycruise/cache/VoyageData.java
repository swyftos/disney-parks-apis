package com.disney.cruise.disneycruise.cache;

import android.content.Context;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.model.VoyageDayPort;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Deprecated
public class VoyageData extends VoyageShipData {
    private static VoyageData instance;
    private VoyageDayPort voyageDayPort;

    public interface Callback {
        void onExecutionFailure();

        void onExecutionSuccessful();
    }

    private VoyageData(Context context) {
        super(context.getSharedPreferences("generalInfo", 0));
    }

    public static synchronized VoyageData getInstance() {
        try {
            if (instance == null) {
                instance = new VoyageData(DclApplication.getInstance().getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public void refreshVoyageDay() {
        refreshVoyageDay(null);
    }

    public void refreshVoyageDay(final Callback callback) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.disney.cruise.disneycruise.cache.VoyageData$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$refreshVoyageDay$0(callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshVoyageDay$0(Callback callback) {
        try {
            this.voyageDayPort = DCLDatabaseManager.getInstance().getFrontDB().voyageDayDao().getVoyageByDate(OnBoardDateUtils.formatCurrentLocalDate());
            if (callback != null) {
                callback.onExecutionSuccessful();
            }
        } catch (Exception unused) {
            if (callback != null) {
                callback.onExecutionFailure();
            }
        }
    }

    public VoyageDayPort getVoyageDayPort() {
        return this.voyageDayPort;
    }
}
