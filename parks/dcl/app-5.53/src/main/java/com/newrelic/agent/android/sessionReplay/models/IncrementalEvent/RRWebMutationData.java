package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.RRWebNode;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class RRWebMutationData extends RRWebIncrementalData {
    public List<AddRecord> adds;
    public List<AttributeRecord> attributes;
    public List<RemoveRecord> removes;
    public List<TextRecord> texts;

    public RRWebMutationData() {
        this.source = 0;
    }

    public static class AddRecord implements MutationRecord {
        public Integer nextId;
        public RRWebNode node;
        public int parentId;

        public AddRecord(int i, Integer num, RRWebNode rRWebNode) {
            this.parentId = i;
            this.nextId = num;
            this.node = rRWebNode;
        }
    }

    public static class RemoveRecord implements MutationRecord {
        public int id;
        public int parentId;

        public RemoveRecord(int i, int i2) {
            this.parentId = i;
            this.id = i2;
        }
    }

    public static class TextRecord implements MutationRecord {
        public int id;
        public String value;

        public TextRecord(int i, String str) {
            this.id = i;
            this.value = str;
        }
    }

    public static class AttributeRecord implements MutationRecord {
        public Attributes attributes;
        public int id;

        public AttributeRecord(int i, Attributes attributes) {
            this.id = i;
            this.attributes = attributes;
        }
    }
}
