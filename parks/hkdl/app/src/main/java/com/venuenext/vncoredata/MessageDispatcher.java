package com.venuenext.vncoredata;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class MessageDispatcher {
    private static MessageDispatcher instance;
    private List<BaseModule> modules = new ArrayList();

    protected MessageDispatcher() {
    }

    public static MessageDispatcher getInstance() {
        if (instance == null) {
            instance = new MessageDispatcher();
        }
        return instance;
    }

    public void addModule(BaseModule baseModule) {
        this.modules.add(baseModule);
    }

    public Object notifyModuleForEvent(String str, Object obj) {
        Object objNotifyModuleForEvent;
        Iterator<BaseModule> it = this.modules.iterator();
        do {
            objNotifyModuleForEvent = null;
            if (!it.hasNext()) {
                break;
            }
            BaseModule next = it.next();
            if (next != null) {
                objNotifyModuleForEvent = next.notifyModuleForEvent(str, obj);
            }
        } while (objNotifyModuleForEvent == null);
        return objNotifyModuleForEvent;
    }

    public void notifyModuleForEventAsync(String str, Object obj, BaseModule.CallbackImpl callbackImpl) {
        for (BaseModule baseModule : this.modules) {
            if (baseModule != null) {
                baseModule.notifyModuleForEventAsync(str, obj, callbackImpl);
            }
        }
    }
}
