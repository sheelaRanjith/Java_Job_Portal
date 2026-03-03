import React, { createContext, useContext, useMemo, useState } from 'react';

const AuthContext = createContext();

export const AuthProvider = ({ children }) => {
  const [auth, setAuth] = useState(() => JSON.parse(localStorage.getItem('auth') || '{}'));

  const login = (payload) => {
    setAuth(payload);
    localStorage.setItem('auth', JSON.stringify(payload));
  };

  const logout = () => {
    setAuth({});
    localStorage.removeItem('auth');
  };

  const value = useMemo(() => ({ auth, login, logout }), [auth]);
  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
};

export const useAuth = () => useContext(AuthContext);
