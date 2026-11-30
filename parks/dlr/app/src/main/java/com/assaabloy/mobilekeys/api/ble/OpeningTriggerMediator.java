package com.assaabloy.mobilekeys.api.ble;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.b.j;
import com.assaabloy.mobilekeys.api.ble.b.m;
import com.assaabloy.mobilekeys.api.ble.b.q;
import com.assaabloy.mobilekeys.api.ble.b.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class OpeningTriggerMediator extends ManualOpeningTrigger {
    private final List<OpeningTrigger> openingTriggers = new ArrayList();

    public static /* synthetic */ void a(m[] mVarArr, Reader reader, OpeningType openingType, boolean z) {
        mVarArr[0] = z ? m.e : m.b;
    }

    public static /* synthetic */ void b(m[] mVarArr) {
        mVarArr[0] = m.a;
    }

    private q getInternalOpeningTriggerAction(Context context, OpeningTrigger openingTrigger, OpeningTriggerAction openingTriggerAction) {
        final m[] mVarArr = {m.c};
        r.a(context, openingTrigger, openingTriggerAction.openingType(), openingTriggerAction.reader(), new j() { // from class: com.assaabloy.mobilekeys.api.ble.b
            @Override // com.assaabloy.mobilekeys.api.ble.b.j
            public final void run(Reader reader, OpeningType openingType, boolean z) {
                OpeningTriggerMediator.a(mVarArr, reader, openingType, z);
            }
        }, new com.assaabloy.mobilekeys.api.ble.b.f() { // from class: com.assaabloy.mobilekeys.api.ble.c
            @Override // com.assaabloy.mobilekeys.api.ble.b.f
            public final void run() {
                OpeningTriggerMediator.b(mVarArr);
            }
        });
        return new q(mVarArr[0], openingTriggerAction, openingTriggerAction.reader());
    }

    private q onScanReceivedInternalNetworkAware(Context context, Reader reader) {
        synchronized (this.openingTriggers) {
            for (OpeningTrigger openingTrigger : this.openingTriggers) {
                OpeningTriggerAction openingTriggerActionScanReceived = openingTrigger.scanReceived(reader);
                if (openingTriggerActionScanReceived.action() != OpeningTriggerAction.OpeningAction.NONE) {
                    q internalOpeningTriggerAction = getInternalOpeningTriggerAction(context, openingTrigger, openingTriggerActionScanReceived);
                    if (internalOpeningTriggerAction.d() != m.a) {
                        return internalOpeningTriggerAction;
                    }
                }
            }
            return new q(m.a, super.onScanReceived(reader), reader);
        }
    }

    public void add(OpeningTrigger openingTrigger) {
        synchronized (this.openingTriggers) {
            try {
                this.openingTriggers.remove(openingTrigger);
                this.openingTriggers.add(openingTrigger);
                if (isCreated()) {
                    openingTrigger.create(getBleScanner());
                }
                if (isEnabled() && isStarted()) {
                    openingTrigger.start();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void addAll(List<OpeningTrigger> list) {
        Iterator<OpeningTrigger> it = list.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public void clear() {
        removeAll(getOpeningTriggers());
    }

    public List<OpeningTrigger> getOpeningTriggers() {
        ArrayList arrayList;
        synchronized (this.openingTriggers) {
            arrayList = new ArrayList(this.openingTriggers);
        }
        return arrayList;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onCreate() {
        BleScanner bleScanner = getBleScanner();
        synchronized (this.openingTriggers) {
            try {
                Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
                while (it.hasNext()) {
                    it.next().create(bleScanner);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onDestroy() {
        synchronized (this.openingTriggers) {
            try {
                Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
                while (it.hasNext()) {
                    it.next().destroy();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onNoReadersInRange() {
        synchronized (this.openingTriggers) {
            try {
                Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
                while (it.hasNext()) {
                    it.next().noReadersInRange();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onReadersInRange() {
        synchronized (this.openingTriggers) {
            try {
                Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
                while (it.hasNext()) {
                    it.next().readersInRange();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public OpeningTriggerAction onScanReceived(Reader reader) {
        return onScanReceivedInternalNetworkAware(null, reader).c();
    }

    public q onScanReceivedInternal(Context context, Reader reader) {
        return onScanReceivedInternalNetworkAware(context, reader);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onSessionFinished(String str, OpeningStatus openingStatus, OpeningType openingType) {
        synchronized (this.openingTriggers) {
            try {
                Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
                while (it.hasNext()) {
                    it.next().sessionFinished(str, openingStatus, openingType);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onStart() {
        synchronized (this.openingTriggers) {
            try {
                Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
                while (it.hasNext()) {
                    it.next().start();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onStop() {
        synchronized (this.openingTriggers) {
            try {
                Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
                while (it.hasNext()) {
                    it.next().stop();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void remove(OpeningTrigger openingTrigger) {
        synchronized (this.openingTriggers) {
            try {
                if (this.openingTriggers.remove(openingTrigger)) {
                    openingTrigger.destroy();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void removeAll(List<OpeningTrigger> list) {
        Iterator<OpeningTrigger> it = list.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }
}
