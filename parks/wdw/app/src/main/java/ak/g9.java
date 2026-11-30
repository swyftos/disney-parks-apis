package ak;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public interface g9 {
    @NotNull
    int a();

    @Nullable
    Object a(@NotNull ContinuationImpl continuationImpl);

    @NotNull
    cc b();

    @Nullable
    Object b(@NotNull Continuation<? super JSONObject> continuation);

    void c();

    void start();
}
