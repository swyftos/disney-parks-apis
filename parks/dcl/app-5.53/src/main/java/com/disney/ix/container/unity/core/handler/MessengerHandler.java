package com.disney.ix.container.unity.core.handler;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.core.ext.BundleKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MessengerHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/ix/container/unity/core/handler/MessengerHandler;", "Landroid/os/Handler;", "()V", "clients", "", "Landroid/os/Messenger;", "handleMessage", "", "msg", "Landroid/os/Message;", "sendToClients", "type", "", "ix-container-unity-core_dclRelease"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMessengerHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessengerHandler.kt\ncom/disney/ix/container/unity/core/handler/MessengerHandler\n+ 2 Bundle.kt\ncom/disney/ix/core/ext/BundleKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n24#2:53\n1855#3,2:54\n*S KotlinDebug\n*F\n+ 1 MessengerHandler.kt\ncom/disney/ix/container/unity/core/handler/MessengerHandler\n*L\n39#1:53\n41#1:54,2\n*E\n"})
public final class MessengerHandler extends Handler {
    private List<Messenger> clients;

    public MessengerHandler() {
        super(Looper.getMainLooper());
        this.clients = new ArrayList();
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i == 1) {
            List<Messenger> list = this.clients;
            Messenger messenger = msg.replyTo;
            Intrinsics.checkNotNullExpressionValue(messenger, "replyTo");
            list.add(messenger);
            return;
        }
        if (i == 2) {
            this.clients.remove(msg.replyTo);
            return;
        }
        if (i == 3) {
            sendToClients(msg, 3);
        } else if (i == 4) {
            sendToClients(msg, 4);
        } else {
            super.handleMessage(msg);
        }
    }

    private final void sendToClients(Message msg, int type) {
        ArrayList arrayList = new ArrayList();
        Message messageObtain = Message.obtain((Handler) null, type);
        Bundle data = messageObtain.getData();
        Bundle data2 = msg.getData();
        Intrinsics.checkNotNullExpressionValue(data2, "getData(...)");
        data.putParcelable("KEY_BUNDLE_DATA", BundleKt.parcelable(data2, "KEY_BUNDLE_DATA", Bundle.class));
        for (Messenger messenger : this.clients) {
            try {
                messenger.send(messageObtain);
            } catch (RemoteException unused) {
                arrayList.add(messenger);
            }
        }
        this.clients.removeAll(arrayList);
    }
}
