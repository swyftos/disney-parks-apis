package com.disney.hkdlcore.data.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.LocalUiConfigDataSource;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/hkdlcore/data/repository/UiConfigRepository;", C4Constants.LogDomain.DEFAULT, "localUiConfigDataSource", "Lcom/disney/hkdlcore/data/datasource/LocalUiConfigDataSource;", "<init>", "(Lcom/disney/hkdlcore/data/datasource/LocalUiConfigDataSource;)V", "getLocalUiConfig", "Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class UiConfigRepository {
    public static final int $stable = 8;
    private final LocalUiConfigDataSource localUiConfigDataSource;

    @Inject
    public UiConfigRepository(LocalUiConfigDataSource localUiConfigDataSource) {
        Intrinsics.checkNotNullParameter(localUiConfigDataSource, "localUiConfigDataSource");
        this.localUiConfigDataSource = localUiConfigDataSource;
    }

    public final OnePlatformUiConfig getLocalUiConfig() {
        try {
            return this.localUiConfigDataSource.getOnePlatformConfigJsonFromFileStorage();
        } catch (Exception e) {
            e.printStackTrace();
            Objects.toString(Unit.INSTANCE);
            return null;
        }
    }
}
