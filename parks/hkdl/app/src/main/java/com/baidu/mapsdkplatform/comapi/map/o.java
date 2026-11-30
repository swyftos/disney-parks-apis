package com.baidu.mapsdkplatform.comapi.map;

import android.os.Message;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class o {
    private n a;

    o() {
    }

    void a(n nVar) {
        this.a = nVar;
    }

    void b(n nVar) {
        this.a = null;
    }

    void a(Message message) {
        if (message.what != 65289) {
            return;
        }
        int i = message.arg1;
        if (i != 12 && i != 101 && i != 102) {
            switch (i) {
            }
        }
        n nVar = this.a;
        if (nVar != null) {
            nVar.a(i, message.arg2);
        }
    }
}
