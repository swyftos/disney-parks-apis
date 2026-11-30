package com.disney.wdpro.tangram.config.storage;

import androidx.room.RoomDatabase;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001e\u001a\u00020\u0005H&J\b\u0010\u001f\u001a\u00020\u000bH&J\b\u0010 \u001a\u00020\u0010H&J\b\u0010!\u001a\u00020\u0015H&J\b\u0010\"\u001a\u00020\u001aH&R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\t\u001a\u0004\b\u001b\u0010\u001c¨\u0006#"}, d2 = {"Lcom/disney/wdpro/tangram/config/storage/TangramRoomDataBase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "dataSourceDao", "Lcom/disney/wdpro/tangram/config/storage/DataSourceDao;", "getDataSourceDao", "()Lcom/disney/wdpro/tangram/config/storage/DataSourceDao;", "dataSourceDao$delegate", "Lkotlin/Lazy;", "pageDao", "Lcom/disney/wdpro/tangram/config/storage/PageDao;", "getPageDao", "()Lcom/disney/wdpro/tangram/config/storage/PageDao;", "pageDao$delegate", "styleDao", "Lcom/disney/wdpro/tangram/config/storage/StyleDao;", "getStyleDao", "()Lcom/disney/wdpro/tangram/config/storage/StyleDao;", "styleDao$delegate", "tabDao", "Lcom/disney/wdpro/tangram/config/storage/TabDao;", "getTabDao", "()Lcom/disney/wdpro/tangram/config/storage/TabDao;", "tabDao$delegate", "loadedVersionDao", "Lcom/disney/wdpro/tangram/config/storage/LoadedVersionDao;", "getLoadedVersionDao", "()Lcom/disney/wdpro/tangram/config/storage/LoadedVersionDao;", "loadedVersionDao$delegate", "createDataSourceDao", "createPageDao", "createStyleDao", "createTabDao", "createLoadedVersionDao", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TangramRoomDataBase extends RoomDatabase {

    /* JADX INFO: renamed from: dataSourceDao$delegate, reason: from kotlin metadata */
    private final Lazy dataSourceDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.tangram.config.storage.TangramRoomDataBase$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return this.f$0.createDataSourceDao();
        }
    });

    /* JADX INFO: renamed from: pageDao$delegate, reason: from kotlin metadata */
    private final Lazy pageDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.tangram.config.storage.TangramRoomDataBase$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return this.f$0.createPageDao();
        }
    });

    /* JADX INFO: renamed from: styleDao$delegate, reason: from kotlin metadata */
    private final Lazy styleDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.tangram.config.storage.TangramRoomDataBase$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return this.f$0.createStyleDao();
        }
    });

    /* JADX INFO: renamed from: tabDao$delegate, reason: from kotlin metadata */
    private final Lazy tabDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.tangram.config.storage.TangramRoomDataBase$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return this.f$0.createTabDao();
        }
    });

    /* JADX INFO: renamed from: loadedVersionDao$delegate, reason: from kotlin metadata */
    private final Lazy loadedVersionDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.tangram.config.storage.TangramRoomDataBase$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return this.f$0.createLoadedVersionDao();
        }
    });

    public abstract DataSourceDao createDataSourceDao();

    public abstract LoadedVersionDao createLoadedVersionDao();

    public abstract PageDao createPageDao();

    public abstract StyleDao createStyleDao();

    public abstract TabDao createTabDao();

    public final DataSourceDao getDataSourceDao() {
        return (DataSourceDao) this.dataSourceDao.getValue();
    }

    public final LoadedVersionDao getLoadedVersionDao() {
        return (LoadedVersionDao) this.loadedVersionDao.getValue();
    }

    public final PageDao getPageDao() {
        return (PageDao) this.pageDao.getValue();
    }

    public final StyleDao getStyleDao() {
        return (StyleDao) this.styleDao.getValue();
    }

    public final TabDao getTabDao() {
        return (TabDao) this.tabDao.getValue();
    }
}
