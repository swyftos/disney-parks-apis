package com.assaabloy.mobilekeys.api.securesession;

import android.content.Context;
import com.assaabloy.mobilekeys.api.internal.f;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class SecureSessionCallback extends f<SecureSessionListener> {

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.securesession.SecureSessionCallback$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[a.values().length];
            d = iArr;
            try {
                iArr[a.SECURE_SESSION_OPENED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[a.SECURE_SESSION_CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public SecureSessionCallback(Context context) {
        super(context, c.class, new f.d() { // from class: com.assaabloy.mobilekeys.api.securesession.b
            @Override // com.assaabloy.mobilekeys.api.internal.f.d
            public final void eventReceived(Object obj, Object obj2) {
                SecureSessionCallback.a((SecureSessionListener) obj, obj2);
            }
        });
    }

    public static /* synthetic */ void a(SecureSessionListener secureSessionListener, Object obj) {
        c cVar = (c) obj;
        int i = AnonymousClass5.d[cVar.e.ordinal()];
        if (i == 1) {
            secureSessionListener.secureSessionOpened(cVar.b);
        } else if (i == 2) {
            secureSessionListener.secureSessionClosed(cVar.b);
        } else {
            StringBuilder sb = new StringBuilder("Switch statement not exhaustive for ");
            sb.append(a.class.getSimpleName());
            throw new Error(sb.toString());
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f, com.assaabloy.mobilekeys.api.EventReceiver
    public void onEvent(Object obj) {
        super.onEvent(obj);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f
    public void unregisterReceiver() {
        super.unregisterReceiver();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f
    public void registerReceiver(SecureSessionListener secureSessionListener) {
        super.registerReceiver(secureSessionListener);
    }
}
