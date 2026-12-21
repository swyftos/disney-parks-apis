package co.ujet.android.clean.presentation.general;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import co.ujet.android.UjetErrorCallback;
import co.ujet.android.UjetErrorCode;
import co.ujet.android.UjetErrorListener;
import co.ujet.android.UjetStatus;
import co.ujet.android.clean.data.company.source.CompanyLocalDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class UjetErrorHandler {
    public final Context a;
    public final UjetErrorCallback b;
    public final UjetErrorListener c;
    public final CompanyLocalDataSource d;

    public UjetErrorHandler(UjetErrorCallback ujetErrorCallback, UjetErrorListener ujetErrorListener, Context context, CompanyLocalDataSource companyLocalDataSource) {
        this.b = ujetErrorCallback;
        this.c = ujetErrorListener;
        this.a = context.getApplicationContext();
        this.d = companyLocalDataSource;
    }

    public final void a(int i) {
        boolean zOnError;
        if (UjetInternal.getStatus() != UjetStatus.None) {
            return;
        }
        UjetErrorListener ujetErrorListener = this.c;
        if (ujetErrorListener != null) {
            zOnError = ujetErrorListener.onError(i);
            Logger.d("UjetErrorListener is called %s Handled %s", UjetErrorCode.getErrorString(i), Boolean.valueOf(zOnError));
        } else {
            zOnError = false;
        }
        UjetErrorCallback ujetErrorCallback = this.b;
        if (ujetErrorCallback != null && !zOnError) {
            ujetErrorCallback.onError(i);
            Logger.d("UjetErrorCallback is called %s", UjetErrorCode.getErrorString(i));
            zOnError = true;
        }
        if (!zOnError) {
            if (UjetErrorCode.hasErrorCode(i)) {
                this.d.a(new LoadDataCallback<Company>() { // from class: co.ujet.android.clean.presentation.general.UjetErrorHandler.1
                    @Override // co.ujet.android.clean.domain.LoadDataCallback
                    public final void a(Object obj) {
                        Company company = (Company) obj;
                        if (company.l()) {
                            if (company.g() != null) {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + company.g()));
                                intent.setFlags(268435456);
                                UjetErrorHandler.this.a.startActivity(intent);
                                return;
                            }
                            String str = Configuration.Companion.a().d;
                            if (str != null) {
                                Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:".concat(str)));
                                intent2.setFlags(268435456);
                                UjetErrorHandler.this.a.startActivity(intent2);
                            }
                        }
                    }

                    @Override // co.ujet.android.clean.domain.LoadDataCallback
                    public final void a() {
                        String str = Configuration.Companion.a().d;
                        if (str != null) {
                            Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:".concat(str)));
                            intent.setFlags(268435456);
                            UjetErrorHandler.this.a.startActivity(intent);
                        }
                    }
                });
            }
            Logger.d("Not error handled %s", UjetErrorCode.getErrorString(i));
        }
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        LocalBroadcastManager.getInstance(context).sendBroadcast(new Intent("co.ujet.broadcast.close_sdk"));
    }
}
