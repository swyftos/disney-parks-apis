package com.urbanairship.actions;

import androidx.annotation.NonNull;
import com.tagcommander.lib.p000serverside.schemas.TCVideoEventPropertiesNames;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.channel.AttributeEditor;
import com.urbanairship.json.JsonValue;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class SetAttributesAction extends Action {

    @NonNull
    public static final String DEFAULT_REGISTRY_NAME = "set_attributes_action";

    @NonNull
    public static final String DEFAULT_REGISTRY_SHORT_NAME = "^a";

    @Override // com.urbanairship.actions.Action
    @NonNull
    public ActionResult perform(@NonNull ActionArguments actionArguments) {
        if (actionArguments.getValue().getMap() != null) {
            if (actionArguments.getValue().getMap().containsKey(TCVideoEventPropertiesNames.TCV_CHANNEL)) {
                AttributeEditor attributeEditorEditAttributes = UAirship.shared().getChannel().editAttributes();
                Iterator it = actionArguments.getValue().getMap().opt(TCVideoEventPropertiesNames.TCV_CHANNEL).optMap().getMap().entrySet().iterator();
                while (it.hasNext()) {
                    handleAttributeActions(attributeEditorEditAttributes, (Map.Entry) it.next());
                }
                attributeEditorEditAttributes.apply();
            }
            if (actionArguments.getValue().getMap().containsKey(FetchDeviceInfoAction.NAMED_USER_ID_KEY)) {
                AttributeEditor attributeEditorEditAttributes2 = UAirship.shared().getContact().editAttributes();
                Iterator it2 = actionArguments.getValue().getMap().opt(FetchDeviceInfoAction.NAMED_USER_ID_KEY).optMap().getMap().entrySet().iterator();
                while (it2.hasNext()) {
                    handleAttributeActions(attributeEditorEditAttributes2, (Map.Entry) it2.next());
                }
                attributeEditorEditAttributes2.apply();
            }
        }
        return ActionResult.newEmptyResult();
    }

    @Override // com.urbanairship.actions.Action
    public boolean acceptsArguments(@NonNull ActionArguments actionArguments) {
        if (actionArguments.getValue().isNull() || actionArguments.getValue().getMap() == null) {
            return false;
        }
        JsonValue jsonValueOpt = actionArguments.getValue().getMap().opt(TCVideoEventPropertiesNames.TCV_CHANNEL);
        JsonValue jsonValue = JsonValue.NULL;
        if (jsonValueOpt != jsonValue && !areAttributeMutationsValid(jsonValueOpt)) {
            return false;
        }
        JsonValue jsonValueOpt2 = actionArguments.getValue().getMap().opt(FetchDeviceInfoAction.NAMED_USER_ID_KEY);
        if (jsonValueOpt2 == jsonValue || areAttributeMutationsValid(jsonValueOpt2)) {
            return (jsonValueOpt == jsonValue && jsonValueOpt2 == jsonValue) ? false : true;
        }
        return false;
    }

    private boolean areAttributeMutationsValid(JsonValue jsonValue) {
        if (jsonValue.getMap() == null) {
            return false;
        }
        JsonValue jsonValueOpt = jsonValue.optMap().opt("set");
        JsonValue jsonValue2 = JsonValue.NULL;
        if (jsonValueOpt != jsonValue2 && !isSetAttributeMutationValid(jsonValueOpt)) {
            return false;
        }
        JsonValue jsonValueOpt2 = jsonValue.optMap().opt("remove");
        return jsonValueOpt2 == jsonValue2 || isRemoveAttributeMutationValid(jsonValueOpt2);
    }

    private boolean isSetAttributeMutationValid(JsonValue jsonValue) {
        return jsonValue.getMap() != null;
    }

    private boolean isRemoveAttributeMutationValid(JsonValue jsonValue) {
        return jsonValue.getList() != null;
    }

    private void handleAttributeActions(AttributeEditor attributeEditor, Map.Entry entry) {
        String str = (String) entry.getKey();
        str.hashCode();
        if (str.equals("remove")) {
            Iterator it = ((JsonValue) entry.getValue()).optList().getList().iterator();
            while (it.hasNext()) {
                attributeEditor.removeAttribute(((JsonValue) it.next()).optString());
            }
        } else if (str.equals("set")) {
            for (Map.Entry entry2 : ((JsonValue) entry.getValue()).optMap().entrySet()) {
                setAttribute(attributeEditor, (String) entry2.getKey(), ((JsonValue) entry2.getValue()).getValue());
            }
        }
    }

    private void setAttribute(AttributeEditor attributeEditor, String str, Object obj) {
        if (obj instanceof Integer) {
            attributeEditor.setAttribute(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            attributeEditor.setAttribute(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Float) {
            attributeEditor.setAttribute(str, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            attributeEditor.setAttribute(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof String) {
            attributeEditor.setAttribute(str, (String) obj);
        } else if (obj instanceof Date) {
            attributeEditor.setAttribute(str, (Date) obj);
        } else {
            UALog.w("SetAttributesAction - Invalid value type for the key: %s", str);
        }
    }

    public static class SetAttributesPredicate implements ActionRegistry.Predicate {
        @Override // com.urbanairship.actions.ActionRegistry.Predicate
        public boolean apply(@NonNull ActionArguments actionArguments) {
            return 1 != actionArguments.getSituation();
        }
    }
}
