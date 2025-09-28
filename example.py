# Example code that asks for your name and says hello
def get_name():
    n = input("What is your name: ")
    return n
print("Welcome to the Python Greeter!")
name = get_name()
print("Hello, "+name+"!")

"""
Outputs:
Welcome to the Python Greeter!
What is your name: Alex
Hello, Alex!
"""