package io.heap.core.entitlement.contract;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import com.venuenext.vncoredata.utils.Utils;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lio/heap/core/entitlement/contract/EntitlementProvider;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "getEnvironment", "()Ljava/lang/String;", StorageUtil.StorageKeyNames.ENVIRONMENT, Utils.Str.EMPTY_STRING, "getEntitlements", "()Ljava/util/List;", "entitlements", "core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public interface EntitlementProvider {
    @NotNull
    List<Object> getEntitlements();

    @NotNull
    String getEnvironment();
}
