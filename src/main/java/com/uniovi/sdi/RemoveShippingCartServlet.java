package com.uniovi.sdi;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.HashMap;

@WebServlet(name = "RemoveShippingCartServlet", value = "/RemoveFromShoppingCart")
public class RemoveShippingCartServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException {
        HttpSession session = request.getSession();
        HashMap<String, Integer> cart =
                (HashMap<String, Integer>) session.getAttribute("cart");
        if (cart != null) {
            String product = request.getParameter("product");
            if (product != null) {
                removeFromShoppingCart(cart, product);
            }
        }
        request.setAttribute("selectedItems", cart);
        getServletContext().getRequestDispatcher("/cart.jsp").forward(request, response);
    }

    private void removeFromShoppingCart(HashMap<String, Integer> cart, String productKey) {

        int productCount = cart.get(productKey);
        if(productCount > 1)
            cart.put(productKey, productCount - 1);
        else
            cart.remove(productKey);
    }
}
