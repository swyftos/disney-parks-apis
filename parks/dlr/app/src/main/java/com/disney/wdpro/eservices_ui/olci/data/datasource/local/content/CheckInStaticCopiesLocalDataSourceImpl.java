package com.disney.wdpro.eservices_ui.olci.data.datasource.local.content;

import android.content.Context;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSourceImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "checkInStaticCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopies;", "getCheckInStaticCopies", "setOlciCouchbaseStaticContent", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInStaticCopiesLocalDataSourceImpl implements CheckInStaticCopiesLocalDataSource {
    public static final int $stable = 8;

    @Nullable
    private CheckInStaticCopies checkInStaticCopies;

    @NotNull
    private final Context context;

    @Inject
    public CheckInStaticCopiesLocalDataSourceImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource
    @Nullable
    public CheckInStaticCopies getCheckInStaticCopies() {
        return this.checkInStaticCopies;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource
    public void setOlciCouchbaseStaticContent(@Nullable CheckInStaticCopies checkInStaticCopies) {
        this.checkInStaticCopies = checkInStaticCopies;
    }
}
