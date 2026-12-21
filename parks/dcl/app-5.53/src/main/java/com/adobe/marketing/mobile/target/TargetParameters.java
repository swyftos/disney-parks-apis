package com.adobe.marketing.mobile.target;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class TargetParameters {
    private static final String CLASS_NAME = "TargetParameters";
    private final TargetOrder order;
    private final Map<String, String> parameters;
    private final TargetProduct product;
    private final Map<String, String> profileParameters;

    private TargetParameters(Builder builder) {
        Map<String, String> map;
        this.parameters = builder.parameters == null ? new HashMap<>() : builder.parameters;
        if (builder.profileParameters == null) {
            map = new HashMap<>();
        } else {
            map = builder.profileParameters;
        }
        this.profileParameters = map;
        this.product = builder.product;
        this.order = builder.order;
    }

    public Map<String, String> getParameters() {
        return this.parameters;
    }

    public Map<String, String> getProfileParameters() {
        return this.profileParameters;
    }

    public TargetProduct getProduct() {
        return this.product;
    }

    public TargetOrder getOrder() {
        return this.order;
    }

    static TargetParameters merge(List<TargetParameters> list) {
        Builder builder = new Builder();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (list == null) {
            return builder.build();
        }
        TargetProduct targetProduct = null;
        TargetOrder targetOrder = null;
        for (TargetParameters targetParameters : list) {
            if (targetParameters != null) {
                try {
                    Map<String, String> map3 = targetParameters.parameters;
                    if (map3 != null && map3.size() > 0) {
                        map.putAll(targetParameters.parameters);
                        map.remove("");
                    }
                } catch (Exception e) {
                    Log.warning("Target", CLASS_NAME, "Failed to merge parameters, (%s)", new Object[]{e});
                }
                try {
                    Map<String, String> map4 = targetParameters.profileParameters;
                    if (map4 != null && map4.size() > 0) {
                        map2.putAll(targetParameters.profileParameters);
                        map2.remove("");
                    }
                } catch (Exception e2) {
                    Log.warning("Target", CLASS_NAME, "Failed to merge profile parameters, (%s)", new Object[]{e2});
                }
                TargetProduct targetProduct2 = targetParameters.product;
                if (targetProduct2 != null) {
                    targetProduct = targetProduct2;
                }
                TargetOrder targetOrder2 = targetParameters.order;
                if (targetOrder2 != null) {
                    targetOrder = targetOrder2;
                }
            }
        }
        return builder.parameters(map).profileParameters(map2).product(targetProduct).order(targetOrder).build();
    }

    public static class Builder {
        private TargetOrder order;
        private Map<String, String> parameters;
        private TargetProduct product;
        private Map<String, String> profileParameters;

        public Builder() {
        }

        public Builder(Map<String, String> map) {
            this.parameters = map;
        }

        public Builder parameters(Map<String, String> map) {
            this.parameters = map;
            return this;
        }

        public Builder profileParameters(Map<String, String> map) {
            this.profileParameters = map;
            return this;
        }

        public Builder product(TargetProduct targetProduct) {
            this.product = targetProduct;
            return this;
        }

        public Builder order(TargetOrder targetOrder) {
            this.order = targetOrder;
            return this;
        }

        public TargetParameters build() {
            return new TargetParameters(this);
        }
    }

    public Map<String, Object> toEventData() {
        HashMap map = new HashMap();
        map.put("parameters", this.parameters);
        map.put("profileParameters", this.profileParameters);
        TargetOrder targetOrder = this.order;
        if (targetOrder != null) {
            map.put("order", targetOrder.toEventData());
        }
        TargetProduct targetProduct = this.product;
        if (targetProduct != null) {
            map.put("product", targetProduct.toEventData());
        }
        return map;
    }

    static TargetParameters fromEventData(Map<String, Object> map) {
        if (TargetUtils.isNullOrEmpty(map)) {
            Log.debug("Target", CLASS_NAME, "Cannot create TargetParameters object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        try {
            Map<String, String> stringMap = DataReader.getStringMap(map, "parameters");
            Map<String, String> stringMap2 = DataReader.getStringMap(map, "profileParameters");
            Map<String, String> stringMap3 = DataReader.getStringMap(map, "product");
            return new Builder().parameters(stringMap).profileParameters(stringMap2).order(TargetOrder.fromEventData(DataReader.getTypedMap(Object.class, map, "order"))).product(TargetProduct.fromEventData(stringMap3)).build();
        } catch (DataReaderException unused) {
            Log.warning("Target", CLASS_NAME, "Cannot create TargetProduct object, provided data contains invalid fields.", new Object[0]);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TargetParameters targetParameters = (TargetParameters) obj;
            Map<String, String> map = this.parameters;
            if (map == null ? targetParameters.parameters != null : !map.equals(targetParameters.parameters)) {
                return false;
            }
            Map<String, String> map2 = this.profileParameters;
            if (map2 == null ? targetParameters.profileParameters != null : !map2.equals(targetParameters.profileParameters)) {
                return false;
            }
            TargetOrder targetOrder = this.order;
            if (targetOrder == null ? targetParameters.order != null : !targetOrder.equals(targetParameters.order)) {
                return false;
            }
            TargetProduct targetProduct = this.product;
            if (targetProduct != null) {
                return targetProduct.equals(targetParameters.product);
            }
            if (targetParameters.product == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.parameters, this.profileParameters, this.order, this.product);
    }
}
