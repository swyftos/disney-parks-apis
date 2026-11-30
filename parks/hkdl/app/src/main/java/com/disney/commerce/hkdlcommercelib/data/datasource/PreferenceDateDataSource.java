package com.disney.commerce.hkdlcommercelib.data.datasource;

import android.content.Context;
import android.content.SharedPreferences;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bJ\b\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/datasource/PreferenceDateDataSource;", C4Constants.LogDomain.DEFAULT, "context", "Landroid/content/Context;", "dataSourceUtils", "Lcom/disney/commerce/hkdlcommercelib/data/datasource/DataSourceUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/commerce/hkdlcommercelib/data/datasource/DataSourceUtils;)V", "getStoredUpdatedTime", "Ljava/util/Date;", "key", C4Constants.LogDomain.DEFAULT, "setStoredUpdatedTime", C4Constants.LogDomain.DEFAULT, "dateString", "getPrefs", "Landroid/content/SharedPreferences;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPreferenceDateDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferenceDateDataSource.kt\ncom/disney/commerce/hkdlcommercelib/data/datasource/PreferenceDateDataSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,32:1\n1#2:33\n*E\n"})
public final class PreferenceDateDataSource {
    public static final int $stable = 8;
    private final Context context;
    private final DataSourceUtils dataSourceUtils;

    @Inject
    public PreferenceDateDataSource(Context context, DataSourceUtils dataSourceUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataSourceUtils, "dataSourceUtils");
        this.context = context;
        this.dataSourceUtils = dataSourceUtils;
    }

    private final SharedPreferences getPrefs() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("kSharedPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final Date getStoredUpdatedTime(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = getPrefs().getString(key, null);
        if (string != null) {
            return this.dataSourceUtils.parseDate(string);
        }
        return null;
    }

    public final void setStoredUpdatedTime(String key, String dateString) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        getPrefs().edit().putString(key, dateString).apply();
    }
}
