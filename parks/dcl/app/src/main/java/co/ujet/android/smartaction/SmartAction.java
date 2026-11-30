package co.ujet.android.smartaction;

import android.content.Context;
import co.ujet.android.smartaction.data.SmartActionType;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/smartaction/SmartAction;", "Ljava/io/Serializable;", "<init>", "()V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public abstract class SmartAction implements Serializable {
    public abstract SmartActionType a();

    public abstract void a(Context context);
}
