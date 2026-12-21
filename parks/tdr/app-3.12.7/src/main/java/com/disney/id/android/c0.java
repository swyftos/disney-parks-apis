package com.disney.id.android;

import java.util.List;
import org.json.JSONObject;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: Session.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001:\u0002\u000f\u0012J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004J'\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H&¢\u0006\u0004\b\u000f\u0010\u0007J/\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u00198&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/id/android/c0;", "", "", "e", "()Z", "Lza/G;", "a", "()V", "g", "Lcom/disney/id/android/OptionalConfigs;", "optionalConfigs", "", "conversationId", "f", "(Lcom/disney/id/android/OptionalConfigs;Ljava/lang/String;)V", "b", "Lcom/disney/id/android/c0$c;", "callback", "c", "(Lcom/disney/id/android/c0$c;Lcom/disney/id/android/OptionalConfigs;Ljava/lang/String;)V", "", "delayUntilRefresh", "sourceEventInfo", "h", "(JLjava/lang/String;Ljava/lang/String;)V", "Lcom/disney/id/android/c0$b;", "getOwner", "()Lcom/disney/id/android/c0$b;", "d", "(Lcom/disney/id/android/c0$b;)V", "owner", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public interface c0 {

    /* JADX INFO: compiled from: Session.kt */
    @Metadata(k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class a {
        public static /* synthetic */ void a(c0 c0Var, OptionalConfigs optionalConfigs, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: end");
            }
            if ((i10 & 1) != 0) {
                optionalConfigs = null;
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            c0Var.f(optionalConfigs, str);
        }
    }

    /* JADX INFO: compiled from: Session.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/c0$b;", "", "Lorg/json/JSONObject;", "ppuData", "", "conversationId", "Lza/G;", "c", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "", "ppus", "a", "(Ljava/util/List;)V", "Lcom/disney/id/android/OneIDError;", "error", "d", "(Lcom/disney/id/android/OneIDError;)V", "b", "()V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public interface b {
        void a(List<Object> ppus);

        void b();

        void c(JSONObject ppuData, String conversationId);

        void d(OneIDError error);
    }

    /* JADX INFO: compiled from: Session.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/id/android/c0$c;", "", "Lza/G;", "a", "()V", "Lcom/disney/id/android/OneIDError;", "error", "b", "(Lcom/disney/id/android/OneIDError;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public interface c {
        void a();

        void b(OneIDError error);
    }

    void a();

    void b();

    void c(c callback, OptionalConfigs optionalConfigs, String conversationId);

    void d(b bVar);

    boolean e();

    void f(OptionalConfigs optionalConfigs, String conversationId);

    boolean g();

    void h(long delayUntilRefresh, String conversationId, String sourceEventInfo);
}
