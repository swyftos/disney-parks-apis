package com.disney.wdpro.eservices_ui.commons.config;

import com.disney.wdpro.eservices_ui.commons.dto.DatabaseInfoEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fH'J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/DatabaseInfoDao;", "", "<init>", "()V", "insertDatabaseInfo", "", "databaseInfo", "Lcom/disney/wdpro/eservices_ui/commons/dto/DatabaseInfoEntity;", "(Lcom/disney/wdpro/eservices_ui/commons/dto/DatabaseInfoEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDatabaseInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDatabaseInfoList", "", "insertDatabaseInfoForTesting", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DatabaseInfoDao {
    @Nullable
    public abstract Object getDatabaseInfo(@NotNull Continuation<? super DatabaseInfoEntity> continuation);

    @NotNull
    public abstract List<DatabaseInfoEntity> getDatabaseInfoList();

    @Nullable
    public abstract Object insertDatabaseInfo(@NotNull DatabaseInfoEntity databaseInfoEntity, @NotNull Continuation<? super Long> continuation);

    public abstract long insertDatabaseInfoForTesting(@NotNull DatabaseInfoEntity databaseInfo);
}
