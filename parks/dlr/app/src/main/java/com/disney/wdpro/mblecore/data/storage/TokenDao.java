package com.disney.wdpro.mblecore.data.storage;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H'J!\u0010\u000b\u001a\u00020\u00072\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\r\"\u00020\u0004H'¢\u0006\u0002\u0010\u000eJ\b\u0010\u000b\u001a\u00020\u0007H'J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H'J\u0016\u0010\u0010\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mblecore/data/storage/TokenDao;", "", "getAll", "", "Lcom/disney/wdpro/mblecore/data/storage/MbleTokenEntity;", "loadAllUnusedIds", "insertAll", "", "mbleTokenList", "deleteOne", "mbleTokenEntity", "deleteAll", "mbleTokenEntities", "", "([Lcom/disney/wdpro/mblecore/data/storage/MbleTokenEntity;)V", "update", "updateAll", "mbleTokenEntityList", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TokenDao {
    void deleteAll();

    void deleteAll(@NotNull MbleTokenEntity... mbleTokenEntities);

    void deleteOne(@NotNull MbleTokenEntity mbleTokenEntity);

    @NotNull
    List<MbleTokenEntity> getAll();

    void insertAll(@NotNull List<MbleTokenEntity> mbleTokenList);

    @NotNull
    List<MbleTokenEntity> loadAllUnusedIds();

    void update(@NotNull MbleTokenEntity mbleTokenEntity);

    void updateAll(@NotNull List<MbleTokenEntity> mbleTokenEntityList);
}
