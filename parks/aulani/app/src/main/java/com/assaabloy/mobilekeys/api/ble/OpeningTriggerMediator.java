package com.assaabloy.mobilekeys.api.ble;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.internal.DoNotOpenNetworkAction;
import com.assaabloy.mobilekeys.api.ble.internal.DoOpenNetworkAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import νεββρλνλοϕγώγθθ.κκκκκϐϐ;
import νεββρλνλοϕγώγθθ.κκκϐϐκϐ;
import νεββρλνλοϕγώγθθ.κϐϐκϐκϐ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class OpeningTriggerMediator extends ManualOpeningTrigger {
    private final List<OpeningTrigger> openingTriggers = new ArrayList();

    private κκκϐϐκϐ getInternalOpeningTriggerAction(Context context, OpeningTrigger openingTrigger, OpeningTriggerAction openingTriggerAction) {
        final κϐϐκϐκϐ[] r8 = {κϐϐκϐκϐ.ѹѹѹѹѹѹ0479};
        κκκκκϐϐ.ННН041DН041D041D(context, openingTrigger, openingTriggerAction.openingType(), openingTriggerAction.reader(), new DoOpenNetworkAction() { // from class: com.assaabloy.mobilekeys.api.ble.OpeningTriggerMediator$$ExternalSyntheticLambda0
            @Override // com.assaabloy.mobilekeys.api.ble.internal.DoOpenNetworkAction
            public final void run(Reader reader, OpeningType openingType, boolean z) {
                OpeningTriggerMediator.lambda$getInternalOpeningTriggerAction$0(r8, reader, openingType, z);
            }
        }, new DoNotOpenNetworkAction() { // from class: com.assaabloy.mobilekeys.api.ble.OpeningTriggerMediator$$ExternalSyntheticLambda1
            @Override // com.assaabloy.mobilekeys.api.ble.internal.DoNotOpenNetworkAction
            public final void run() {
                OpeningTriggerMediator.lambda$getInternalOpeningTriggerAction$1(r8);
            }
        });
        return new κκκϐϐκϐ(r8[0], openingTriggerAction, openingTriggerAction.reader());
    }

    static /* synthetic */ void lambda$getInternalOpeningTriggerAction$0(κϐϐκϐκϐ[] r0, Reader reader, OpeningType openingType, boolean z) {
        r0[0] = z ? κϐϐκϐκϐ.ѹѹ0479ѹѹѹ0479 : κϐϐκϐκϐ.ѹ0479ѹѹѹѹ0479;
    }

    static /* synthetic */ void lambda$getInternalOpeningTriggerAction$1(κϐϐκϐκϐ[] r2) {
        r2[0] = κϐϐκϐκϐ.ѹ04790479047904790479ѹ;
    }

    private κκκϐϐκϐ onScanReceivedInternalNetworkAware(Context context, Reader reader) {
        synchronized (this.openingTriggers) {
            for (OpeningTrigger openingTrigger : this.openingTriggers) {
                OpeningTriggerAction openingTriggerActionScanReceived = openingTrigger.scanReceived(reader);
                if (openingTriggerActionScanReceived.action() != OpeningTriggerAction.OpeningAction.NONE) {
                    κκκϐϐκϐ internalOpeningTriggerAction = getInternalOpeningTriggerAction(context, openingTrigger, openingTriggerActionScanReceived);
                    if (internalOpeningTriggerAction.ННН041D041DН041D() != κϐϐκϐκϐ.ѹ04790479047904790479ѹ) {
                        return internalOpeningTriggerAction;
                    }
                }
            }
            return new κκκϐϐκϐ(κϐϐκϐκϐ.ѹ04790479047904790479ѹ, super.onScanReceived(reader), reader);
        }
    }

    public void add(OpeningTrigger openingTrigger) {
        synchronized (this.openingTriggers) {
            this.openingTriggers.remove(openingTrigger);
            this.openingTriggers.add(openingTrigger);
            if (isCreated()) {
                openingTrigger.create(getBleScanner());
            }
            if (isEnabled() && isStarted()) {
                openingTrigger.start();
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
            Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
            while (it.hasNext()) {
                it.next().create(bleScanner);
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onDestroy() {
        synchronized (this.openingTriggers) {
            Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
            while (it.hasNext()) {
                it.next().destroy();
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onNoReadersInRange() {
        synchronized (this.openingTriggers) {
            Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
            while (it.hasNext()) {
                it.next().noReadersInRange();
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onReadersInRange() {
        synchronized (this.openingTriggers) {
            Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
            while (it.hasNext()) {
                it.next().readersInRange();
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public OpeningTriggerAction onScanReceived(Reader reader) {
        return onScanReceivedInternalNetworkAware(null, reader).Н041D041DН041DН041D();
    }

    public κκκϐϐκϐ onScanReceivedInternal(Context context, Reader reader) {
        return onScanReceivedInternalNetworkAware(context, reader);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onSessionFinished(String str, OpeningStatus openingStatus, OpeningType openingType) {
        synchronized (this.openingTriggers) {
            Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
            while (it.hasNext()) {
                it.next().sessionFinished(str, openingStatus, openingType);
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onStart() {
        synchronized (this.openingTriggers) {
            Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
            while (it.hasNext()) {
                it.next().start();
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.OpeningTrigger
    public void onStop() {
        synchronized (this.openingTriggers) {
            Iterator<OpeningTrigger> it = this.openingTriggers.iterator();
            while (it.hasNext()) {
                it.next().stop();
            }
        }
    }

    public void remove(OpeningTrigger openingTrigger) {
        synchronized (this.openingTriggers) {
            if (this.openingTriggers.remove(openingTrigger)) {
                openingTrigger.destroy();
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
