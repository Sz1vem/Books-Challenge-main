package com.aluraChallenges.bukap.services;

public interface IDataTransformer {
    <T> T transform(String json, Class<T> clase);
}
