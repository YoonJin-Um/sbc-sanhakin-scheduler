package kr.go.sanhakin.common.util;

import com.fasterxml.jackson.databind.JsonNode;

public class JsonUtil {

    public static Integer getInt(JsonNode n, String field) {
        return n.path(field).isNull() ? null : n.path(field).asInt();
    }

    public static String getStr(JsonNode n, String field) {
        return n.path(field).isMissingNode() ? null : n.path(field).asText(null);
    }
}
