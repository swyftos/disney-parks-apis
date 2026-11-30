package bb;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001JG\u0010\n\u001a\u00020\b\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\u0012\u0004\u0012\u00020\b0\u0005H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lbb/g;", "", "T", "Lbb/q;", "request", "Lkotlin/Function1;", "Lfb/l;", "Lbb/t;", "", "callback", "a", "(Lbb/q;Lkotlin/jvm/functions/Function1;)V", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface g {
    <T> void a(@NotNull q<T> request, @NotNull Function1<? super fb.l<HttpResponse<T>>, Unit> callback);
}
