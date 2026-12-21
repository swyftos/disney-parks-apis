package com.facebook.soloader.recovery;

import android.content.Context;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class DefaultRecoveryStrategyFactory implements RecoveryStrategyFactory {
    private final BaseApkPathHistory mBaseApkPathHistory;
    private final Context mContext;
    private final int mRecoveryFlags;

    public DefaultRecoveryStrategyFactory(Context context, int i) {
        this.mContext = context;
        this.mRecoveryFlags = i;
        BaseApkPathHistory baseApkPathHistory = new BaseApkPathHistory(5);
        this.mBaseApkPathHistory = baseApkPathHistory;
        baseApkPathHistory.recordPathIfNew(context.getApplicationInfo().sourceDir);
    }

    @Override // com.facebook.soloader.recovery.RecoveryStrategyFactory
    public RecoveryStrategy get() {
        return new CompositeRecoveryStrategy(new DetectDataAppMove(this.mContext, this.mBaseApkPathHistory), new CheckBaseApkExists(this.mContext, this.mBaseApkPathHistory), new WaitForAsyncInit(), new CheckOnDiskStateDataApp(this.mContext), new ReunpackBackupSoSources(this.mRecoveryFlags), new CheckOnDiskStateDataData(), new ReunpackNonBackupSoSources(), new WaitForAsyncInit());
    }
}
