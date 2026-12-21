package com.disney.ix.container.core;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.ix.container.core.ContainerConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: BaseContainer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/ix/container/core/BaseContainer;", "D", "Lcom/disney/ix/container/core/ContainerConfig;", BaseTLSIdentity.CERT_ATTRIBUTE_COUNTRY, "", "<init>", "()V", "", Guest.DATA, "", "respondToContainer", "(Ljava/lang/String;)V", "eventToContainer", "ix-container-core_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class BaseContainer<D, C extends ContainerConfig<D>> {
    protected abstract void eventToContainer(String data);

    protected abstract void respondToContainer(String data);
}
