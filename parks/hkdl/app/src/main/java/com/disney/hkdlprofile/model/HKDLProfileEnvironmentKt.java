package com.disney.hkdlprofile.model;

import android.content.Context;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.utilities.LocaleUtility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"hkdlProfileEnvironment", "Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "Landroid/content/Context;", "hkdlprofile_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class HKDLProfileEnvironmentKt {
    public static final HKDLProfileEnvironment hkdlProfileEnvironment(final Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return new HKDLProfileEnvironment() { // from class: com.disney.hkdlprofile.model.HKDLProfileEnvironmentKt.hkdlProfileEnvironment.1
            @Override // com.disney.hkdlprofile.model.HKDLProfileEnvironment
            public String getHKDLProfileWebViewBaseUrl() {
                HKDLCoreComponentProvider applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
                return applicationContext.getHKDLCoreComponent().hkdlCoreEnvironment().getHKDLBaseUrl();
            }

            @Override // com.disney.hkdlprofile.model.HKDLProfileEnvironment
            public String getLanguageCode() {
                return LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, (LocaleUtility.LocaleType) null, 1, (Object) null);
            }
        };
    }
}
