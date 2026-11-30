package co.ujet.android.common.audio;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.UjetCallService$audioRouterListener$1;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;

/* JADX INFO: loaded from: classes2.dex */
public class AudioRouter implements BluetoothProfile.ServiceListener {
    public final Context a;
    public AudioManager b;
    public Listener c;
    public RouteTarget d;
    public RouteTarget e;
    public int f;
    public BluetoothHeadset g;
    public boolean h;
    public final BroadcastReceiver i;

    public interface Listener {
        void a();

        void a(RouteTarget routeTarget);

        void b();
    }

    public enum RouteTarget {
        Phone,
        Speakerphone,
        Bluetooth
    }

    public AudioRouter(Context context, UjetCallService$audioRouterListener$1 ujetCallService$audioRouterListener$1) {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: co.ujet.android.common.audio.AudioRouter.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String strValueOf;
                String action = intent.getAction();
                if (action == null) {
                    return;
                }
                if (!action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED")) {
                    if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                        AudioRouter.this.a(intent);
                        return;
                    }
                    return;
                }
                AudioRouter audioRouter = AudioRouter.this;
                audioRouter.getClass();
                int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
                int intExtra2 = intent.getIntExtra("android.media.extra.SCO_AUDIO_PREVIOUS_STATE", -1);
                audioRouter.f = intExtra;
                if ((intExtra == 0 || intExtra == -1) && audioRouter.d == RouteTarget.Bluetooth) {
                    if (audioRouter.e == RouteTarget.Speakerphone) {
                        audioRouter.e();
                    } else {
                        audioRouter.d();
                    }
                }
                String strValueOf2 = AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT;
                if (intExtra2 == 1) {
                    strValueOf = AnalyticsConstants.INTERNET_CONNECTED;
                } else if (intExtra2 == 2) {
                    strValueOf = "Connecting";
                } else if (intExtra2 == 0) {
                    strValueOf = "Disconnected";
                } else if (intExtra2 == -1) {
                    strValueOf = AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT;
                } else {
                    strValueOf = String.valueOf("Invalid: " + intExtra2);
                }
                if (intExtra == 1) {
                    strValueOf2 = AnalyticsConstants.INTERNET_CONNECTED;
                } else if (intExtra == 2) {
                    strValueOf2 = "Connecting";
                } else if (intExtra == 0) {
                    strValueOf2 = "Disconnected";
                } else if (intExtra != -1) {
                    strValueOf2 = String.valueOf("Invalid: " + intExtra);
                }
                Logger.b("onScoAudioStateUpdated %s -> %s", strValueOf, strValueOf2);
            }
        };
        this.i = broadcastReceiver;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        this.b = audioManager;
        this.d = RouteTarget.Phone;
        this.c = ujetCallService$audioRouterListener$1;
        if (audioManager == null || audioManager.isBluetoothScoAvailableOffCall()) {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter == null) {
                Logger.f("Bluetooth is not available on this device", new Object[0]);
                return;
            }
            defaultAdapter.getProfileProxy(applicationContext, this, 1);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            applicationContext.registerReceiver(broadcastReceiver, intentFilter);
            this.h = true;
        }
    }

    public final boolean a() {
        BluetoothHeadset bluetoothHeadset = this.g;
        return bluetoothHeadset != null && bluetoothHeadset.getConnectedDevices().size() > 0;
    }

    public final void b() {
        BluetoothAdapter defaultAdapter;
        this.c = null;
        AudioManager audioManager = this.b;
        if (audioManager != null) {
            if (this.f != 0) {
                audioManager.stopBluetoothSco();
                this.b.setBluetoothScoOn(false);
            }
            this.b = null;
        }
        if (this.h) {
            this.a.unregisterReceiver(this.i);
            this.h = false;
        }
        if (this.g == null || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
            return;
        }
        defaultAdapter.closeProfileProxy(1, this.g);
    }

    public final boolean c() {
        if (this.b == null || this.g == null || !a()) {
            return false;
        }
        int i = this.f;
        if (i != 1 && i != 2) {
            this.b.startBluetoothSco();
        }
        this.b.setSpeakerphoneOn(false);
        this.b.setBluetoothScoOn(true);
        RouteTarget routeTarget = this.d;
        RouteTarget routeTarget2 = RouteTarget.Bluetooth;
        if (routeTarget != routeTarget2) {
            this.e = routeTarget;
        }
        this.d = routeTarget2;
        Listener listener = this.c;
        if (listener != null) {
            listener.a(routeTarget2);
        }
        Logger.a("Routed an audio to the Bluetooth headset");
        return true;
    }

    public final void d() {
        AudioManager audioManager = this.b;
        if (audioManager == null) {
            return;
        }
        if (this.f != 0) {
            audioManager.stopBluetoothSco();
        }
        this.b.setBluetoothScoOn(false);
        this.b.setSpeakerphoneOn(false);
        RouteTarget routeTarget = this.d;
        RouteTarget routeTarget2 = RouteTarget.Phone;
        if (routeTarget != routeTarget2) {
            this.e = routeTarget;
        }
        this.d = routeTarget2;
        Listener listener = this.c;
        if (listener != null) {
            listener.a(routeTarget2);
        }
        Logger.a("Routed an audio to the phone speaker");
    }

    public final void e() {
        AudioManager audioManager = this.b;
        if (audioManager == null) {
            return;
        }
        if (this.f != 0) {
            audioManager.stopBluetoothSco();
        }
        this.b.setBluetoothScoOn(false);
        this.b.setSpeakerphoneOn(true);
        RouteTarget routeTarget = this.d;
        RouteTarget routeTarget2 = RouteTarget.Speakerphone;
        if (routeTarget != routeTarget2) {
            this.e = routeTarget;
        }
        this.d = routeTarget2;
        Listener listener = this.c;
        if (listener != null) {
            listener.a(routeTarget2);
        }
        Logger.a("Routed an audio to the phone speaker as speakerphone mode");
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        Listener listener;
        if (i == 1) {
            BluetoothHeadset bluetoothHeadset = (BluetoothHeadset) bluetoothProfile;
            this.g = bluetoothHeadset;
            if (bluetoothHeadset.getConnectedDevices().size() > 0 && (listener = this.c) != null) {
                listener.a();
            }
            Logger.a("Bluetooth service is connected");
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i) {
        if (i == 1) {
            Logger.a("Bluetooth service is disconnected");
            this.g = null;
            Listener listener = this.c;
            if (listener != null) {
                listener.b();
            }
            if (this.d == RouteTarget.Bluetooth) {
                if (this.e == RouteTarget.Speakerphone) {
                    e();
                } else {
                    d();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Code duplicated, block: B:11:0x003b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    /* JADX WARN: Code duplicated, block: B:13:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Code duplicated, block: B:15:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0047, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x0066, please report this as an issue */
    public final void a(Intent intent) {
        Runnable runnable;
        String strValueOf;
        String strValueOf2;
        int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
        int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        if (intExtra != 2) {
            if (intExtra == 0) {
                runnable = new Runnable() { // from class: co.ujet.android.common.audio.AudioRouter.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        Listener listener = AudioRouter.this.c;
                        if (listener != null) {
                            listener.b();
                        }
                    }
                };
            }
            strValueOf = "Disconnecting";
            if (intExtra2 == 1) {
                strValueOf2 = "Connecting";
            } else if (intExtra2 == 2) {
                strValueOf2 = AnalyticsConstants.INTERNET_CONNECTED;
            } else if (intExtra2 == 0) {
                strValueOf2 = "Disconnected";
            } else if (intExtra2 == 3) {
                strValueOf2 = "Disconnecting";
            } else {
                strValueOf2 = String.valueOf("Invalid: " + intExtra2);
            }
            if (intExtra == 1) {
                strValueOf = "Connecting";
            } else if (intExtra == 2) {
                strValueOf = AnalyticsConstants.INTERNET_CONNECTED;
            } else if (intExtra == 0) {
                strValueOf = "Disconnected";
            } else if (intExtra != 3) {
                strValueOf = String.valueOf("Invalid: " + intExtra);
            }
            Logger.b("onBluetoothHeadsetConnectionChanged %s %s -> %s", bluetoothDevice, strValueOf2, strValueOf);
        }
        runnable = new Runnable() { // from class: co.ujet.android.common.audio.AudioRouter.2
            @Override // java.lang.Runnable
            public final void run() {
                Listener listener = AudioRouter.this.c;
                if (listener != null) {
                    listener.a();
                }
            }
        };
        MainLooper.postDelayed(runnable, 1000L);
        strValueOf = "Disconnecting";
        if (intExtra2 == 1) {
            strValueOf2 = "Connecting";
        } else if (intExtra2 == 2) {
            strValueOf2 = AnalyticsConstants.INTERNET_CONNECTED;
        } else if (intExtra2 == 0) {
            strValueOf2 = "Disconnected";
        } else if (intExtra2 == 3) {
            strValueOf2 = "Disconnecting";
        } else {
            strValueOf2 = String.valueOf("Invalid: " + intExtra2);
        }
        if (intExtra == 1) {
            strValueOf = "Connecting";
        } else if (intExtra == 2) {
            strValueOf = AnalyticsConstants.INTERNET_CONNECTED;
        } else if (intExtra == 0) {
            strValueOf = "Disconnected";
        } else if (intExtra != 3) {
            strValueOf = String.valueOf("Invalid: " + intExtra);
        }
        Logger.b("onBluetoothHeadsetConnectionChanged %s %s -> %s", bluetoothDevice, strValueOf2, strValueOf);
    }
}
