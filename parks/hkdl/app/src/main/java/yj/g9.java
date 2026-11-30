package yj;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface g9 {
    int a();

    Object a(ContinuationImpl continuationImpl);

    Object b(Continuation<? super JSONObject> continuation);

    cc b();

    void c();

    void start();
}
