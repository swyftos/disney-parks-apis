package org.apache.tika.config;

import java.util.Map;
import org.apache.tika.exception.TikaConfigException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface Initializable {
    void checkInitialization(InitializableProblemHandler initializableProblemHandler) throws TikaConfigException;

    void initialize(Map<String, Param> map) throws TikaConfigException;
}
