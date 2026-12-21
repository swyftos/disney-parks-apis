package com.disney.ix.container.unity.core;

import com.unity3d.player.UnityPlayer;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class UnityInteropManager {
    private static final String INTEROP_EVENT_RESPONSE = "NativeEventResponse";
    private static final String INTEROP_GAMEOBJECT = "InteropApi";
    private static final String INTEROP_REQUEST_RESPONSE = "NativeResponse";
    private static UnityInteropManager instance;
    private final ArrayList<InteropEventListener> interopListeners = new ArrayList<>();
    private String game = null;

    public static UnityInteropManager getInstance() {
        if (instance == null) {
            instance = new UnityInteropManager();
        }
        return instance;
    }

    public void addInteropListener(InteropEventListener interopEventListener) {
        if (this.interopListeners.contains(interopEventListener)) {
            return;
        }
        this.interopListeners.add(interopEventListener);
    }

    public void removeInteropListener(InteropEventListener interopEventListener) {
        this.interopListeners.remove(interopEventListener);
    }

    public String getGame() {
        return this.game;
    }

    public void setGame(String str) {
        this.game = str;
    }

    public void makeRequest(final String str) {
        this.interopListeners.forEach(new Consumer() { // from class: com.disney.ix.container.unity.core.UnityInteropManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((InteropEventListener) obj).onRequest(str);
            }
        });
    }

    public void registerEvent(final String str) {
        this.interopListeners.forEach(new Consumer() { // from class: com.disney.ix.container.unity.core.UnityInteropManager$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((InteropEventListener) obj).onRegisterEvent(str);
            }
        });
    }

    public void unregisterEvent(final String str) {
        this.interopListeners.forEach(new Consumer() { // from class: com.disney.ix.container.unity.core.UnityInteropManager$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((InteropEventListener) obj).onUnregisterEvent(str);
            }
        });
    }

    public void sendRequestResponse(String str) {
        UnityPlayer.UnitySendMessage(INTEROP_GAMEOBJECT, INTEROP_REQUEST_RESPONSE, str);
    }

    public void sendEventResponse(String str) {
        UnityPlayer.UnitySendMessage(INTEROP_GAMEOBJECT, INTEROP_EVENT_RESPONSE, str);
    }
}
