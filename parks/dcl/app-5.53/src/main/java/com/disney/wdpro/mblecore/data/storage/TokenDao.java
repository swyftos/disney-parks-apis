package com.disney.wdpro.mblecore.data.storage;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: TokenDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0003H'¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0003H'¢\u0006\u0004\b\u0010\u0010\rJ\u001d\u0010\u0012\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0012\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mblecore/data/storage/TokenDao;", "", "", "Lcom/disney/wdpro/mblecore/data/storage/MbleTokenEntity;", "getAll", "()Ljava/util/List;", "loadAllUnusedIds", "mbleTokenList", "", "insertAll", "(Ljava/util/List;)V", "mbleTokenEntity", "deleteOne", "(Lcom/disney/wdpro/mblecore/data/storage/MbleTokenEntity;)V", "deleteAll", "()V", "update", "mbleTokenEntityList", "updateAll", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TokenDao {
    void deleteAll();

    void deleteOne(MbleTokenEntity mbleTokenEntity);

    List<MbleTokenEntity> getAll();

    void insertAll(List<MbleTokenEntity> mbleTokenList);

    List<MbleTokenEntity> loadAllUnusedIds();

    void update(MbleTokenEntity mbleTokenEntity);

    void updateAll(List<MbleTokenEntity> mbleTokenEntityList);
}
