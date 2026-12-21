package kotlin.coroutines;

import kotlin.Metadata;
import okhttp3.HttpUrl;
import org.jivesoftware.smackx.message_markup.element.ListElement;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/InactiveNodeList;", "Lkotlinx/coroutines/Incomplete;", ListElement.ELEMENT, "Lkotlinx/coroutines/NodeList;", "<init>", "(Lkotlinx/coroutines/NodeList;)V", "getList", "()Lkotlinx/coroutines/NodeList;", "isActive", HttpUrl.FRAGMENT_ENCODE_SET, "()Z", "toString", HttpUrl.FRAGMENT_ENCODE_SET, "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class InactiveNodeList implements Incomplete {
    private final NodeList list;

    @Override // kotlin.coroutines.Incomplete
    /* JADX INFO: renamed from: isActive */
    public boolean getIsActive() {
        return false;
    }

    public InactiveNodeList(NodeList nodeList) {
        this.list = nodeList;
    }

    @Override // kotlin.coroutines.Incomplete
    public NodeList getList() {
        return this.list;
    }

    public String toString() {
        return super.toString();
    }
}
