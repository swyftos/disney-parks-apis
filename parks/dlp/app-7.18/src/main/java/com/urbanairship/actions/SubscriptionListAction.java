package com.urbanairship.actions;

import androidx.annotation.NonNull;
import androidx.core.util.ObjectsCompat;
import com.tagcommander.lib.p000serverside.schemas.TCVideoEventPropertiesNames;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.base.Supplier;
import com.urbanairship.channel.SubscriptionListEditor;
import com.urbanairship.contacts.Scope;
import com.urbanairship.contacts.ScopedSubscriptionListEditor;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class SubscriptionListAction extends Action {

    @NonNull
    public static final String ALT_DEFAULT_REGISTRY_NAME = "edit_subscription_list_action";

    @NonNull
    public static final String ALT_DEFAULT_REGISTRY_SHORT_NAME = "^sl";

    @NonNull
    public static final String DEFAULT_REGISTRY_NAME = "subscription_list_action";

    @NonNull
    public static final String DEFAULT_REGISTRY_SHORT_NAME = "^sla";
    private final Supplier channelEditorSupplier;
    private final Supplier contactEditorSupplier;

    public SubscriptionListAction() {
        this(new Supplier() { // from class: com.urbanairship.actions.SubscriptionListAction$$ExternalSyntheticLambda0
            public final Object get() {
                return SubscriptionListAction.lambda$new$0();
            }
        }, new Supplier() { // from class: com.urbanairship.actions.SubscriptionListAction$$ExternalSyntheticLambda1
            public final Object get() {
                return SubscriptionListAction.lambda$new$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SubscriptionListEditor lambda$new$0() {
        return UAirship.shared().getChannel().editSubscriptionLists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScopedSubscriptionListEditor lambda$new$1() {
        return UAirship.shared().getContact().editSubscriptionLists();
    }

    SubscriptionListAction(Supplier supplier, Supplier supplier2) {
        this.channelEditorSupplier = supplier;
        this.contactEditorSupplier = supplier2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
    /* JADX WARN: Code duplicated, block: B:19:0x0081  */
    @Override // com.urbanairship.actions.Action
    @NonNull
    public ActionResult perform(@NonNull ActionArguments actionArguments) {
        byte b;
        SubscriptionListEditor subscriptionListEditor = (SubscriptionListEditor) ObjectsCompat.requireNonNull((SubscriptionListEditor) this.channelEditorSupplier.get());
        ScopedSubscriptionListEditor scopedSubscriptionListEditor = (ScopedSubscriptionListEditor) ObjectsCompat.requireNonNull((ScopedSubscriptionListEditor) this.contactEditorSupplier.get());
        Iterator it = actionArguments.getValue().toJsonValue().optList().iterator();
        while (it.hasNext()) {
            try {
                JsonMap jsonMapRequireMap = ((JsonValue) it.next()).requireMap();
                String strRequireString = jsonMapRequireMap.require("list").requireString();
                String strRequireString2 = jsonMapRequireMap.require("type").requireString();
                String strRequireString3 = jsonMapRequireMap.require("action").requireString();
                int iHashCode = strRequireString2.hashCode();
                if (iHashCode != 738950403) {
                    if (iHashCode == 951526432 && strRequireString2.equals("contact")) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                } else if (strRequireString2.equals(TCVideoEventPropertiesNames.TCV_CHANNEL)) {
                    b = 0;
                } else {
                    b = -1;
                }
                if (b == 0) {
                    applyChannelOperation(subscriptionListEditor, strRequireString, strRequireString3);
                } else if (b == 1) {
                    applyContactOperation(scopedSubscriptionListEditor, strRequireString, strRequireString3, Scope.fromJson(jsonMapRequireMap.require("scope")));
                }
            } catch (JsonException e) {
                UALog.e(e, "Invalid argument", new Object[0]);
                return ActionResult.newErrorResult(e);
            }
        }
        subscriptionListEditor.apply();
        scopedSubscriptionListEditor.apply();
        return ActionResult.newResult(actionArguments.getValue());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
    private void applyContactOperation(ScopedSubscriptionListEditor scopedSubscriptionListEditor, String str, String str2, Scope scope) throws JsonException {
        str2.hashCode();
        if (str2.equals("subscribe")) {
            scopedSubscriptionListEditor.subscribe(str, scope);
        } else {
            if (str2.equals("unsubscribe")) {
                scopedSubscriptionListEditor.unsubscribe(str, scope);
                return;
            }
            throw new JsonException("Invalid action: " + str2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
    private void applyChannelOperation(SubscriptionListEditor subscriptionListEditor, String str, String str2) throws JsonException {
        str2.hashCode();
        if (str2.equals("subscribe")) {
            subscriptionListEditor.subscribe(str);
        } else {
            if (str2.equals("unsubscribe")) {
                subscriptionListEditor.unsubscribe(str);
                return;
            }
            throw new JsonException("Invalid action: " + str2);
        }
    }

    @Override // com.urbanairship.actions.Action
    public boolean acceptsArguments(@NonNull ActionArguments actionArguments) {
        return (actionArguments.getValue().isNull() || actionArguments.getSituation() == 1) ? false : true;
    }
}
